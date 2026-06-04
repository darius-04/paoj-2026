package com.pao.proiect.fooddelivery.repository;
import com.pao.proiect.fooddelivery.model.Local;
import com.pao.proiect.fooddelivery.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LocalRepository implements Repository<Local, Integer> {
    @Override public void save(Local entity) {
        String sql = "INSERT INTO localuri (nume, specific) VALUES (?, ?)";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entity.getNume()); ps.setString(2, entity.getSpecific());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) entity.setId(rs.getInt(1)); }
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override public List<Local> findAll() {
        List<Local> list = new ArrayList<>(); String sql = "SELECT * FROM localuri";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Local(rs.getInt("id"), rs.getString("nume"), rs.getString("specific")));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    @Override public void delete(Integer id) {
        String sql = "DELETE FROM localuri WHERE id = ?";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public void saveProdus(int idLocal, String nume, double pret) {
        String sql = "INSERT INTO produse (id_local, nume, pret) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, idLocal); ps.setString(2, nume); ps.setDouble(3, pret); ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override public Optional<Local> findById(Integer id) { return Optional.empty(); }
    @Override public void update(Local entity) {}
}