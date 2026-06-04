package com.pao.proiect.fooddelivery.model;
import java.util.Objects;
public class Client extends Utilizator {
    private String adresaLivrare;
    public Client(int id, String nume, String email, String adresaLivrare) {
        super(id, nume, email); this.adresaLivrare = adresaLivrare;
    }
    @Override public String getRol() { return "CLIENT_STANDARD"; }
    public String getAdresaLivrare() { return adresaLivrare; }
    @Override public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Client client = (Client) o;
        return id == client.id && Objects.equals(email, client.email);
    }
    @Override public int hashCode() { return Objects.hash(id, email); }
}