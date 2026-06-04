package com.pao.proiect.fooddelivery.model;
import java.util.UUID;
public final class CodTracking {
    private final String codUnic; private final long timestampGenerare;
    public CodTracking() {
        this.codUnic = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        this.timestampGenerare = System.currentTimeMillis(); }
    public String getCodUnic() { return codUnic; }
    public long getTimestampGenerare() { return timestampGenerare; }
}