package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.model.Reader;
import java.sql.Date;

public class ReaderDao {
    private final String URL = "jdbc:mysql://localhost:3306/infobeans_event";
    private final String USER = "root";
    private final String PASS = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void addReader(Reader reader) throws SQLException {
        String sql = "INSERT INTO round_reader (result_id, event_name, event_date, evaluator_name, batch_number, position) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, reader.getResultId());
        ps.setString(2, reader.getEventName());
        ps.setDate(3, Date.valueOf(reader.getEventDate()));
        ps.setString(4, reader.getEvaluatorName());
        ps.setInt(5, reader.getBatchNumber());
        ps.setInt(6, reader.getPosition());

        ps.executeUpdate();
    }
 // DISPLAY all Readers
    public List<Reader> getAllReaders() throws SQLException {
        List<Reader> list = new ArrayList<>();
        String sql = "SELECT * FROM round_reader";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int resultId = rs.getInt("result_id");
            String eventName = rs.getString("event_name");
            LocalDate eventDate = rs.getDate("event_date").toLocalDate();
            String evaluatorName = rs.getString("evaluator_name");
            int batchNumber = rs.getInt("batch_number");
            int position = rs.getInt("position");

            Reader r = new Reader(resultId, eventName, eventDate, evaluatorName, batchNumber, position);
            list.add(r);
        }
        return list;
    }
    public void updateReader(Reader reader) {
        String sql = "UPDATE round_reader SET event_name=?, event_date=?, evaluator_name=?, batch_number=?, position=? WHERE result_id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reader.getEventName());
            ps.setDate(2, Date.valueOf(reader.getEventDate()));
            ps.setString(3, reader.getEvaluatorName());
            ps.setInt(4, reader.getBatchNumber());
            ps.setInt(5, reader.getPosition());
            ps.setInt(6, reader.getResultId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
   
 // DELETE Reader
    public void deleteReader(int result_id) throws SQLException {
        String sql = "DELETE FROM round_reader WHERE result_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, result_id);
            ps.executeUpdate();
        }
    }


    }

