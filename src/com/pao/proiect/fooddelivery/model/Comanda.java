package com.pao.proiect.fooddelivery.model;
public class Comanda {
    private int id; private int idClient; private Integer idSofer; private String status; private CodTracking codTracking;
    public Comanda(int id, int idClient, Integer idSofer, String status, CodTracking codTracking) {
        this.id = id;
        this.idClient = idClient;
        this.idSofer = idSofer;
        this.status = status;
        this.codTracking = codTracking;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdClient() { return idClient; }
    public Integer getIdSofer() { return idSofer; }
    public String getStatus() { return status; }
    public CodTracking getCodTracking() { return codTracking; }
}