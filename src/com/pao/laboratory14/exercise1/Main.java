package com.pao.laboratory14.exercise1;

import java.util.*;
import java.util.stream.Collector;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        List<Bilet> bilete = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            String eveniment = scanner.next();
            TipBilet tip = TipBilet.valueOf(scanner.next());
            double pret = scanner.nextDouble();
            bilete.add(new Bilet(id, eveniment, tip, pret));
        }

        String comanda = scanner.next();

        Collector<Bilet, AcumulatorVanzari, RaportVanzari> raportCollector = Collector.of(
                AcumulatorVanzari::new,
                AcumulatorVanzari::add,
                AcumulatorVanzari::combine,
                AcumulatorVanzari::finish
        );

        RaportVanzari raport = bilete.stream().collect(raportCollector);
        for (TipBilet tip : TipBilet.values()) {
            if (raport.getNumarPerTip().containsKey(tip)) {
                long count = raport.getNumarPerTip().get(tip);
                double suma = raport.getIncasariPerTip().get(tip);
                System.out.printf(Locale.US, "%s: count=%d incasari=%.2f RON%n", tip.name(), count, suma);
            }
        }
        if ("RAPORT_COMPLET".equals(comanda)) {
            System.out.println("---");
            System.out.printf(Locale.US, "Total: %.2f RON%n", raport.getTotalGlobal());
            System.out.printf(Locale.US, "Medie: %.2f RON%n", raport.getMedieGlobala());
            System.out.println("Cel mai popular: " +
                    (raport.getTipCelMaiPopular() != null ? raport.getTipCelMaiPopular().name() : "N/A"));
        }

        scanner.close();
    }
}