package com.pao.laboratory14.exercise1;

import java.util.EnumMap;
import java.util.Map;

class AcumulatorVanzari {
    Map<TipBilet, Long> counts = new EnumMap<>(TipBilet.class);
    Map<TipBilet, Double> sums = new EnumMap<>(TipBilet.class);
    long totalCount = 0;
    double totalSum = 0.0;

    public void add(Bilet b) {
        counts.put(b.getTip(), counts.getOrDefault(b.getTip(), 0L) + 1);
        sums.put(b.getTip(), sums.getOrDefault(b.getTip(), 0.0) + b.getPret());
        totalCount++;
        totalSum += b.getPret();
    }

    public AcumulatorVanzari combine(AcumulatorVanzari other) {
        other.counts.forEach((k, v) -> this.counts.put(k, this.counts.getOrDefault(k, 0L) + v));
        other.sums.forEach((k, v) -> this.sums.put(k, this.sums.getOrDefault(k, 0.0) + v));
        this.totalCount += other.totalCount;
        this.totalSum += other.totalSum;
        return this;
    }

    public RaportVanzari finish() {
        double medie = (totalCount == 0) ? 0.0 : (totalSum / totalCount);

        TipBilet popular = null;
        long maxCount = -1;
        for (TipBilet t : TipBilet.values()) {
            long currentCount = counts.getOrDefault(t, 0L);
            if (currentCount > maxCount && currentCount > 0) {
                maxCount = currentCount;
                popular = t;
            }
        }
        return new RaportVanzari(
                new EnumMap<>(counts),
                new EnumMap<>(sums),
                totalSum,
                medie,
                popular
        );
    }
}
