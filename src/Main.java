package com.pao.proiect.fooddelivery;

import com.pao.proiect.fooddelivery.exception.ClientNegasitException;
import com.pao.proiect.fooddelivery.model.*;
import com.pao.proiect.fooddelivery.repository.*;
import com.pao.proiect.fooddelivery.service.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PORNIRE SISTEM FOOD DELIVERY ===");
        try {
            Connection conn = com.pao.proiect.fooddelivery.util.DatabaseConnection.getConnection();
            String schemaSql = new String(Files.readAllBytes(Paths.get("D:\\facultate\\proiect\\platforma_delivery\\resources\\schema.sql")));
            try (Statement stmt = conn.createStatement()) {
                for (String query : schemaSql.split(";")) {
                    if (!query.trim().isEmpty()) {
                        stmt.execute(query);
                    }
                }
                System.out.println("Baza de date SQLite a fost stearsa si recreata cu succes!\n");
            }
        } catch (Exception e) {
            System.err.println("Eroare la crearea tabelelor: " + e.getMessage());
            return; // Oprim execuția dacă nu avem tabele
        }

        ClientService clientService = ClientService.getInstance();
        LocalService localService = LocalService.getInstance();
        SoferRepository soferRepo = new SoferRepository();
        ComandaRepository comandaRepo = new ComandaRepository();
        AuditService audit = AuditService.getInstance();


        System.out.println("-> Generare date: Clienti...");
        Client c1 = new Client(0, "Mihai Popescu", "mihai@gmail.ro", "Bld Iuliu Maniu 12");
        Client c2 = new Client(0, "Darius Buleauca", "darius@gmail.com", "Str Mohorului 6");
        ClientCorporate c3 = new ClientCorporate(0, "Google", "contact@google.ro", "Calea Victoriei 40", "Google SRL", 15.0);
        clientService.adaugaClient(c1);
        clientService.adaugaClient(c2);
        clientService.adaugaClient(c3);


        System.out.println("-> Generare date: Soferi...");
        audit.logActiune("inregistreaza_sofer");
        Sofer s1 = new Sofer(0, "Livrator 1", "livrator@yahoo.com", "B-99-BOS", true);
        soferRepo.save(s1);

        audit.logActiune("inregistreaza_sofer");
        Sofer s2 = new Sofer(0, "Ionut Chirila", "ionut@delivery.com", "GJ-71-BUL", true);
        soferRepo.save(s2);

        System.out.println("-> Generare date: Localuri...");
        Local l1 = new Local(0, "Presto Pizza", "Italian");
        Local l2 = new Local(0, "Burgr Factory", "Fast Food");
        Local l3 = new Local(0, "Sushi Ninja", "Asiatic");
        Local l4 = new Local(0, "Fendi Kebap", "Italian");
        localService.adaugaLocal(l1);
        localService.adaugaLocal(l2);
        localService.adaugaLocal(l3);
        localService.adaugaLocal(l4);


        System.out.println("-> Generare date: Produse...");

        localService.adaugaProdusInMeniu(l1.getId(), "Pizza Diavola", 45.00);
        localService.adaugaProdusInMeniu(l1.getId(), "Paste Carbonara", 38.50);
        localService.adaugaProdusInMeniu(l1.getId(), "Tiramisu", 25.00);
        localService.adaugaProdusInMeniu(l2.getId(), "Burger Clasic", 52.00);
        localService.adaugaProdusInMeniu(l3.getId(), "Sushi Set Premium", 85.00);
        localService.adaugaProdusInMeniu(l3.getId(), "Ramen cu Pui", 40.00);
        localService.adaugaProdusInMeniu(l4.getId(), "Cheese Kebap", 42.00);

        System.out.println("\n--- TESTARE OPERATIUNI ---");
        try {
            clientService.cautaClientDupaId(9999);
        } catch (ClientNegasitException e) {
            System.out.println("Exceptie prinsa: " + e.getMessage());
        }

        System.out.println("Stergem localul 'Burgr Factory' (ID: " + l2.getId() + ")");
        localService.stergeLocal(l2.getId());


        System.out.println("\nRestaurante active sortate alfabetic:");
        localService.listeazaToateSortateAlfabetic().forEach(l -> System.out.println(" - " + l.getNume() + " (Specific: " + l.getSpecific() + ")"));


        System.out.println("\nExecutam tranzactiile de comenzi...");


        audit.logActiune("plaseaza_comanda_tranzactie");
        Comanda com1 = new Comanda(0, c1.getId(), s1.getId(), "PENDING", new CodTracking());
        List<ArticolComanda> cos1 = new ArrayList<>();
        cos1.add(new ArticolComanda(0, 1, 2));
        cos1.add(new ArticolComanda(0, 3, 1));

        audit.logActiune("plaseaza_comanda_tranzactie");
        Comanda com2 = new Comanda(0, c3.getId(), s2.getId(), "LIVRATA", new CodTracking());
        List<ArticolComanda> cos2 = new ArrayList<>();
        cos2.add(new ArticolComanda(0, 5, 5));

        audit.logActiune("plaseaza_comanda_tranzactie");
        Comanda com3 = new Comanda(0, c2.getId(), null, "PENDING", new CodTracking());
        List<ArticolComanda> cos3 = new ArrayList<>();
        cos3.add(new ArticolComanda(0, 7, 1));

        try {
            comandaRepo.plaseazaComandaTranzactie(com1, cos1);
            comandaRepo.plaseazaComandaTranzactie(com2, cos2);
            comandaRepo.plaseazaComandaTranzactie(com3, cos3);
            System.out.println("     -> 3 Comenzi salvate cu succes!");
        } catch (Exception e) {
            System.out.println("     -> Tranzacția a eșuat: " + e.getMessage());
        }

        // 9
        System.out.println("\n[JOIN 1] Doar Comenzile PENDING (Active) cu numele clientilor:");
        audit.logActiune("interogare_comenzi_active");
        comandaRepo.obtineComenziActiveCuClienti().forEach(System.out::println);

        System.out.println("\n[JOIN 2] Top localuri în functie de numarul de produse din meniu:");
        audit.logActiune("interogare_top_localuri");
        comandaRepo.obtineTopLocaluriDupaMeniu().forEach(System.out::println);

        System.out.println("\n[JOIN 3] Istoric complet (demonstreaza LEFT JOIN pentru comanda fara sofer):");
        audit.logActiune("interogare_complet_comenzi");
        comandaRepo.obtineDetaliiCompleteComenzi().forEach(System.out::println);

        // 10
        System.out.println("\n[MAP] Clienti indexati in Map dupa email:");
        clientService.obtineMapClientiDupaEmail().forEach((email, client) -> {
            System.out.println(" Key: " + email + "  =>  Value: " + client.getNume());
        });

        System.out.println("\n=== DEMO FINALIZAT! Fisierul 'audit.csv' contine acum toate actiunile. ===");
    }
}