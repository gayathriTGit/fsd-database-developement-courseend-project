package com.example.dao;

import com.example.model.Participant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ParticipantDOAImpl implements ParticipantDAO{

    // JDBC URL pointing at the SQlite database
    private final String jdbcURL = "jdbc:sqlite:/Users/ritet/OneDrive/Documents/Coding/Caltech/FSD bootcamp/course 2/GymManagementSystem/Zumba.db";

    @Override
    public void addParticipant(Participant participant) throws SQLException {
        String sql = "INSERT INTO participants(fullname, address, citystate, email, phone, batchid) " +
                     "       VALUES(?, ?, ?, ?, ? ,?)";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, participant.getFullName());
            ps.setString(2, participant.getAddress());
            ps.setString(3, participant.getCityState());
            ps.setString(4, participant.getEmail());
            ps.setString(5, participant.getPhone());
            ps.setInt(6, participant.getBatchId());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Participant> getAllParticipants() throws SQLException {
        List<Participant> list = new ArrayList<>();
        String sql = "SELECT participants.id, participants.fullname, participants.email, batches.name || ' ' || batches.time as batchInfo   " +
                     "FROM participants LEFT JOIN batches ON participants.batchid = batches.id";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Participant(
                        rs.getInt("id"),
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getString("batchInfo")
                ));
            }
        }
        return list;
    }

    @Override
    public void deleteParticipant(int id) throws SQLException {
        // Delete the participant
        String sql = "DELETE FROM participants WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean updateParticipant(Participant participant) throws SQLException {
        String sql = "UPDATE participants SET fullname = ?, address = ?, cityState = ?, " +
                     "    email = ?, phone = ?, batchid = ? WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setString(1, participant.getFullName());
            stmt.setString(2, participant.getAddress());
            stmt.setString(3, participant.getCityState());
            stmt.setString(4, participant.getEmail());
            stmt.setString(5, participant.getPhone());
            stmt.setInt(6, participant.getBatchId());
            stmt.setInt(7, participant.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public Participant getParticipant(int id) throws SQLException {
        String sql = "SELECT id, fullname, address, citystate, email, phone, batchid FROM Participants WHERE id = ?";
        try (Connection c = DriverManager.getConnection(jdbcURL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Participant(
                            rs.getInt("id"),
                            rs.getString("fullname"),
                            rs.getString("address"),
                            rs.getString("citystate"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getInt("batchid")
                    );
                }
                return null;
            }
        }
    }
}
