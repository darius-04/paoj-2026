package com.pao.proiect.fooddelivery.repository;
import com.pao.proiect.fooddelivery.model.ArticolComanda;
import com.pao.proiect.fooddelivery.model.Comanda;
import com.pao.proiect.fooddelivery.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ComandaRepository implements Repository<Comanda, Integer> {
    public void plaseazaComandaTranzactie(Comanda comanda, List<ArticolComanda> articole) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        String sqlC = "INSERT INTO comenzi (id_client, id_sofer, status, cod_tracking, timestamp_generare) VALUES (?, ?, ?, ?, ?)";
        String sqlA = "INSERT INTO articole_comanda (id_comanda, id_produs, cantitate) VALUES (?, ?, ?)";
        try (PreparedStatement psC = conn.prepareStatement(sqlC, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psA = conn.prepareStatement(sqlA)) {
            psC.setInt(1, comanda.getIdClient());
            if (comanda.getIdSofer() != null) psC.setInt(2, comanda.getIdSofer()); else psC.setNull(2, Types.INTEGER);
            psC.setString(3, comanda.getStatus()); psC.setString(4, comanda.getCodTracking().getCodUnic());
            psC.setLong(5, comanda.getCodTracking().getTimestampGenerare());
            psC.executeUpdate();
            int idComandaGen;
            try (ResultSet rs = psC.getGeneratedKeys()) {
                if (rs.next()) { idComandaGen = rs.getInt(1); comanda.setId(idComandaGen); }
                else throw new SQLException("Eroare ID");
            }
            for (ArticolComanda art : articole) {
                psA.setInt(1, idComandaGen); psA.setInt(2, art.getIdProdus()); psA.setInt(3, art.getCantitate()); psA.addBatch();
            }
            psA.executeBatch();
            conn.commit();
        } catch (SQLException e) { conn.rollback(); throw e; }
        finally { conn.setAutoCommit(true); }
    }
    public List<String> obtineComenziActiveCuClienti() {
        List<String> res = new ArrayList<>();
        String sql = "SELECT c.id, cl.nume, c.status FROM comenzi c JOIN clienti cl ON c.id_client = cl.id WHERE c.status = 'PENDING'";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) res.add("Comanda ID: " + rs.getInt("id") + " | Client: " + rs.getString("nume"));
        } catch (SQLException e) { e.printStackTrace(); }
        return res;
    }
    public List<String> obtineTopLocaluriDupaMeniu() {
        List<String> res = new ArrayList<>();
        String sql = "SELECT l.nume, COUNT(p.id) AS total FROM localuri l LEFT JOIN produse p ON l.id = p.id_local GROUP BY l.id ORDER BY total DESC";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) res.add("Restaurant: " + rs.getString("nume") + " -> " + rs.getInt("total") + " produse");
        } catch (SQLException e) { e.printStackTrace(); }
        return res;
    }
    public List<String> obtineDetaliiCompleteComenzi() {
        List<String> res = new ArrayList<>();
        String sql = "SELECT c.id, cl.nume AS nc, s.nume AS ns FROM comenzi c JOIN clienti cl ON c.id_client = cl.id LEFT JOIN soferi s ON c.id_sofer = s.id";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) res.add("Comanda #" + rs.getInt("id") + " | Client: " + rs.getString("nc") + " | Șofer: " + (rs.getString("ns") != null ? rs.getString("ns") : "Neasignat"));
        } catch (SQLException e) { e.printStackTrace(); }
        return res;
    }

    @Override public void save(Comanda entity) {} @Override public Optional<Comanda> findById(Integer id) { return Optional.empty(); }
    @Override public List<Comanda> findAll() { return new ArrayList<>(); } @Override public void update(Comanda entity) {} @Override public void delete(Integer id) {}
}