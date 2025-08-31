package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.model.Guest; 
public class GuestDao {
	private final String URL = "jdbc:mysql://localhost:3306/infobeans_event";
    private final String USER = "root";
    private final String PASS = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public void addGuest(Guest gt) throws SQLException {
        String sql = "INSERT INTO guests (guest_id, name, job_role, batch_id, topic, date) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, gt.getGuestId());
        ps.setString(2, gt.getName());
        ps.setString(3, gt.getJobRole());
        ps.setInt(4, gt.getBatchId()); 
        ps.setString(5, gt.getTopic());
        ps.setDate(6, gt.getDate());

        ps.executeUpdate();
    }
    public List<Guest> getAllGuests() throws SQLException {
        List<Guest> list = new ArrayList<>();
        String sql = "SELECT * FROM guests";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int guestId = rs.getInt("guest_id");
            String name = rs.getString("name");
            String jobRole = rs.getString("job_role");
            int batchId = rs.getInt("batch_id");
            String topic = rs.getString("topic");
            Date date = rs.getDate("date"); 
            
            Guest g = new Guest(guestId, name, jobRole, batchId, topic, date);
            list.add(g);
        }
        return list;
    }
 // GuestDao.java
    public void updateGuest(Guest guest) throws SQLException {
        String sql = "UPDATE guests SET name=?, job_role=?, batch_id=?, topic=?, date=? WHERE guest_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, guest.getName());
            ps.setString(2, guest.getJobRole());
            ps.setInt(3, guest.getBatchId());
            ps.setString(4, guest.getTopic());
            ps.setDate(5, guest.getDate());
            ps.setInt(6, guest.getGuestId());

            ps.executeUpdate();
        }
    }
 // DELETE Guest
    public void deleteGuest(int guestId) {
        String sql = "DELETE FROM guests WHERE guest_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, guestId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
