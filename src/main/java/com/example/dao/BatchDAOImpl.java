package com.example.dao;

import com.example.model.Batch;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BatchDAOImpl implements BatchDAO{

    // JDBC URL pointing at the SQlite database
    private final String jdbcURL = "jdbc:sqlite:/Users/ritet/OneDrive/Documents/Coding/Caltech/FSD bootcamp/course 2/GymManagementSystem/Zumba.db";

    @Override
    public void addBatch(Batch batch) throws SQLException {
        String sql = "INSERT INTO batches(name, description, time) VALUES(?, ?, ?)";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, batch.getName());
            ps.setString(2, batch.getDescription());
            ps.setString(3, batch.getTime());
            ps.executeUpdate();
        }

    }

    @Override
    public List<Batch> getAllBatches() throws SQLException {
        List<Batch> list = new ArrayList<>();
        String sql = "SELECT id, name, time, description FROM batches";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Batch(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("time")
                ));
            }
        }
        return list;
    }

    @Override
    public void deleteBatch(int id) throws SQLException {
        // First update all participants that reference this batch to set batchid to null
        String updateParticipants = "UPDATE Participants SET batchid = NULL WHERE batchid = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(updateParticipants)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }

        // Then delete the batch
        String sql = "DELETE FROM batches WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean updateBatch(Batch batch) throws SQLException {
        String sql = "UPDATE batches SET name = ?, description = ?, time = ? WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setString(1, batch.getName());
            stmt.setString(2, batch.getDescription());
            stmt.setString(3, batch.getTime());
            stmt.setInt(4, batch.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Batch getBatch(int id) throws SQLException {
        String sql = "SELECT id, name, time, description FROM batches WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Batch(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("time")
                    );
                }
                return null;
            }
        }
    }
}

