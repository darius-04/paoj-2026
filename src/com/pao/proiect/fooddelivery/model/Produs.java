package com.pao.proiect.fooddelivery.model;
public class Produs {
    private int id; private int idLocal; private String nume; private double pret;
    public Produs(int id, int idLocal, String nume, double pret) {
        this.id = id; this.idLocal = idLocal; this.nume = nume; this.pret = pret;
    }
    public int getId() { return id; }
    public int getIdLocal() { return idLocal; }
    public String getNume() { return nume; }
    public double getPret() { return pret; }
}