package com.pao.proiect.fooddelivery.repository;
import com.pao.proiect.fooddelivery.model.Sofer;
import com.pao.proiect.fooddelivery.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SoferRepository implements Repository<Sofer, Integer> {
    @Override public void save(Sofer entity) {
        String sql = "INSERT INTO soferi (nume, email, nr_inmatriculare, disponibil) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, entity.getNume()); ps.setString(2, entity.getEmail());
            ps.setString(3, entity.getNrInmatriculare()); ps.setBoolean(4, entity.isDisponibil());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) entity.setId(rs.getInt(1)); }
        } catch (SQLException e) { e.printStackTrace(); }
    }
    @Override public Optional<Sofer> findById(Integer id) { return Optional.empty(); }
    @Override public List<Sofer> findAll() { return new ArrayList<>(); }
    @Override public void update(Sofer entity) {} @Override public void delete(Integer id) {}
}