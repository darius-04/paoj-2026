package com.pao.laboratory14.exercise2;

import com.pao.laboratory14.exercise1.TipBilet;
import com.pao.laboratory14.exercise2.model.Eveniment;
import com.pao.laboratory14.exercise2.repository.EvenimentRepository;
import com.pao.laboratory14.exercise2.util.DatabaseConnection;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EvenimentRepository repo;

        try {
            repo = new EvenimentRepository();
        } catch (Exception e) {
            System.err.println("Eroare la inițializarea bazei de date: " + e.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String comanda = scanner.next();

            try {
                switch (comanda) {
                    case "ADD":
                        String nume = scanner.next();
                        String data = scanner.next();
                        int capacitate = scanner.nextInt();
                        TipBilet tip = TipBilet.valueOf(scanner.next());

                        Eveniment ev = new Eveniment(nume, data, capacitate, tip);
                        repo.save(ev);
                        System.out.println("Adaugat: [" + ev.getId() + "] " + ev.getNume());
                        break;

                    case "LIST":
                        for (Eveniment e : repo.findAll()) {
                            System.out.println(e.toString());
                        }
                        break;

                    case "DELETE":
                        int idToDelete = scanner.nextInt();
                        int deletedRows = repo.deleteImpl(idToDelete);
                        if (deletedRows > 0) {
                            System.out.println("Sters: " + idToDelete);
                        } else {
                            System.out.println("Nu exista: " + idToDelete);
                        }
                        break;

                    case "COUNT":
                        int total = repo.count();
                        System.out.println("Total: " + total);
                        break;

                    default:
                        break;
                }
            } catch (Exception e) {
                System.err.println("Eroare la executarea comenzii " + comanda + ": " + e.getMessage());
            }
        }

        scanner.close();
        try {
            DatabaseConnection.getInstance().close();
        } catch (Exception e) {
            System.err.println("Eroare la închiderea conexiunii: " + e.getMessage());
        }
    }
}