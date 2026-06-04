package com.pao.proiect.fooddelivery.model;
public class ClientCorporate extends Client {
    private String numeCompanie; private double discountProtocol;
    public ClientCorporate(int id, String nume, String email, String adresa, String companie, double discount) {
        super(id, nume, email, adresa);
        this.numeCompanie = companie;
        this.discountProtocol = discount;
    }
    @Override public String getRol() { return "CLIENT_CORPORATE"; }
}