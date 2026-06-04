package com.pao.proiect.fooddelivery.model;
public class Local implements Comparable<Local> {
    private int id; private String nume; private String specific;
    public Local(int id, String nume, String specific) {
        this.id = id;
        this.nume = nume;
        this.specific = specific;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNume() { return nume; }
    public String getSpecific() { return specific; }
    @Override public int compareTo(Local o) {return this.nume.compareToIgnoreCase(o.nume); }
}