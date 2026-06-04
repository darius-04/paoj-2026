package com.pao.proiect.fooddelivery.model;
public class Sofer extends Utilizator {
    private String nrInmatriculare; private boolean disponibil;
    public Sofer(int id, String nume, String email, String nrInmatriculare, boolean disponibil) {
        super(id, nume, email);
        this.nrInmatriculare = nrInmatriculare;
        this.disponibil = disponibil;
    }
    @Override public String getRol() { return "SOFER"; }
    public String getNrInmatriculare() { return nrInmatriculare; }
    public boolean isDisponibil() { return disponibil; }
}