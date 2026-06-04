package com.pao.proiect.fooddelivery.repository;
import com.pao.proiect.fooddelivery.model.Client;
import com.pao.proiect.fooddelivery.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClientRepository implements Repository<Client, Integer> {
    @Override public void save(Client entity) {
        String sql = "INSERT INTO clienti (nume, email, adresa_livrare) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entity.getNume()); ps.setString(2, entity.getEmail()); ps.setString(3, entity.getAdresaLivrare());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) entity.setId(rs.getInt(1)); }
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override public Optional<Client> findById(Integer id) {
        String sql = "SELECT * FROM clienti WHERE id = ?";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(new Client(rs.getInt("id"), rs.getString("nume"), rs.getString("email"), rs.getString("adresa_livrare")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }
    @Override public List<Client> findAll() {
        List<Client> list = new ArrayList<>(); String sql = "SELECT * FROM clienti";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Client(rs.getInt("id"), rs.getString("nume"), rs.getString("email"), rs.getString("adresa_livrare")));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override public void update(Client entity) {} @Override public void delete(Integer id) {}
}