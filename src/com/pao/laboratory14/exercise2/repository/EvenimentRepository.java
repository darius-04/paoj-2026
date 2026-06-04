package com.pao.laboratory14.exercise2.repository;

import com.pao.laboratory14.exercise1.TipBilet;
import com.pao.laboratory14.exercise2.model.Eveniment;
import com.pao.laboratory14.exercise2.util.DatabaseConnection;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EvenimentRepository implements Repository<Eveniment, Integer> {

    public EvenimentRepository() throws SQLException, IOException {
        initSchema();
    }

    private Connection getConn() throws SQLException, IOException {
        return DatabaseConnection.getInstance().getConnection();
    }

    private void initSchema() throws SQLException, IOException {
        try (Statement stmt = getConn().createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS evenimente");
            stmt.execute("CREATE TABLE IF NOT EXISTS evenimente (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nume TEXT NOT NULL, " +
                    "data TEXT NOT NULL, " +
                    "capacitate INTEGER, " +
                    "tip TEXT)");
        }
    }

    private Eveniment mapRow(ResultSet rs) throws SQLException {
        Eveniment e = new Eveniment();
        e.setId(rs.getInt("id"));
        e.setNume(rs.getString("nume"));
        e.setData(rs.getString("data"));
        e.setCapacitate(rs.getInt("capacitate"));
        e.setTip(TipBilet.valueOf(rs.getString("tip")));
        return e;
    }

    @Override
    public void save(Eveniment eveniment) throws SQLException {
        String sql = "INSERT INTO evenimente (nume, data, capacitate, tip) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, eveniment.getNume());
            ps.setString(2, eveniment.getData());
            ps.setInt(3, eveniment.getCapacitate());
            ps.setString(4, eveniment.getTip().name());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    eveniment.setId(keys.getInt(1));
                }
            }
        } catch (IOException e) {
            throw new SQLException(e);
        }
    }

    @Override
    public Optional<Eveniment> findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM evenimente WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (IOException e) {
            throw new SQLException(e);
        }
        return Optional.empty();
    }

    @Override
    public List<Eveniment> findAll() throws SQLException {
        String sql = "SELECT * FROM evenimente ORDER BY id";
        List<Eveniment> lista = new ArrayList<>();
        try (PreparedStatement ps = getConn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        } catch (IOException e) {
            throw new SQLException(e);
        }
        return lista;
    }

    @Override
    public void update(Eveniment eveniment) throws SQLException {
        String sql = "UPDATE evenimente SET nume = ?, data = ?, capacitate = ?, tip = ? WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, eveniment.getNume());
            ps.setString(2, eveniment.getData());
            ps.setInt(3, eveniment.getCapacitate());
            ps.setString(4, eveniment.getTip().name());
            ps.setInt(5, eveniment.getId());
            ps.executeUpdate();
        } catch (IOException e) {
            throw new SQLException(e);
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        deleteImpl(id);
    }

    public int deleteImpl(int id) throws SQLException {
        String sql = "DELETE FROM evenimente WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (IOException e) {
            throw new SQLException(e);
        }
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM evenimente";
        try (PreparedStatement ps = getConn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (IOException e) {
            throw new SQLException(e);
        }
        return 0;
    }
}