package com.pao.proiect.fooddelivery.model;
public class ArticolComanda {
    private int idComanda; private int idProdus; private int cantitate;
    public ArticolComanda(int idComanda, int idProdus, int cantitate) {
        this.idComanda = idComanda;
        this.idProdus = idProdus;
        this.cantitate = cantitate; }
    public int getIdProdus() { return idProdus; }
    public int getCantitate() { return cantitate; }
}