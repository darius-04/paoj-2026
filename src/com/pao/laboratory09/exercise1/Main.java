package com.pao.laboratory09.exercise1;

import java.io.*;
import java.util.*;

public class Main {
    private static final String OUTPUT_FILE = "output/lab09_ex1.ser";

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        List<Tranzactie> tranzactii = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            double suma = scanner.nextDouble();
            String data = scanner.next();
            String contSursa = scanner.next();
            String contDestinatie = scanner.next();
            TipTranzactie tip = TipTranzactie.valueOf(scanner.next());

            Tranzactie t = new Tranzactie(id, suma, data, contSursa, contDestinatie, tip);
            t.setNote("procesat");
            tranzactii.add(t);
        }
        File file = new File(OUTPUT_FILE);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(tranzactii);
        }

        List<Tranzactie> tranzactiiDeserializate;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            tranzactiiDeserializate = (List<Tranzactie>) ois.readObject();
        }

        while (scanner.hasNext()) {
            String comanda = scanner.next();

            switch (comanda) {
                case "LIST":
                    for (Tranzactie t : tranzactiiDeserializate) {
                        System.out.println(t);
                    }
                    break;

                case "FILTER":
                    String prefixLuna = scanner.next();
                    boolean gasit = false;
                    for (Tranzactie t : tranzactiiDeserializate) {
                        if (t.getData().startsWith(prefixLuna)) {
                            System.out.println(t);
                            gasit = true;
                        }
                    }
                    if (!gasit) {
                        System.out.println("Niciun rezultat.");
                    }
                    break;

                case "NOTE":
                    int idCautat = scanner.nextInt();
                    boolean gasitNota = false;
                    for (Tranzactie t : tranzactiiDeserializate) {
                        if (t.getId() == idCautat) {
                            System.out.println("NOTE[" + idCautat + "]: " + t.getNote());
                            gasitNota = true;
                            break;
                        }
                    }
                    if (!gasitNota) {
                        System.out.println("NOTE[" + idCautat + "]: not found");
                    }
                    break;
            }
        }

        scanner.close();
    }
}