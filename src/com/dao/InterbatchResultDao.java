package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.model.InterbatchResult;

public class InterbatchResultDao {
    private final String URL = "jdbc:mysql://localhost:3306/infobeans_event";
    private final String USER = "root";
    private final String PASS = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void addInterbatchResult(InterbatchResult result) throws SQLException {
        String sql = "INSERT INTO interbatch_results (result_id, event_name, event_date, evaluator_name, batch_number, position) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, result.getResultId());
        ps.setString(2, result.getEventName());
        ps.setDate(3, Date.valueOf(result.getEventDate())); // LocalDate → SQL Date
        ps.setString(4, result.getEvaluatorName());
        ps.setInt(5, result.getBatchNumber());
        ps.setInt(6, result.getPosition());

        ps.executeUpdate();
    }
    public void updateResult(InterbatchResult result) {
        String sql = "UPDATE interbatch_results SET event_name=?, event_date=?, evaluator_name=?, batch_number=?, position=? WHERE result_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, result.getEventName());
            ps.setDate(2, Date.valueOf(result.getEventDate()));
            ps.setString(3, result.getEvaluatorName());
            ps.setInt(4, result.getBatchNumber());
            ps.setInt(5, result.getPosition());
            ps.setInt(6, result.getResultId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<InterbatchResult> getAllResults() throws SQLException {
        List<InterbatchResult> list = new ArrayList<>();
        String sql = "SELECT * FROM interbatch_results";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("result_id");
                String name = rs.getString("event_name");
                LocalDate date = rs.getDate("event_date").toLocalDate();
                String evaluator = rs.getString("evaluator_name");
                int batchNo = rs.getInt("batch_number");
                int pos = rs.getInt("position");

                InterbatchResult r = new InterbatchResult();
                r.setResultId(id);
                r.setEventName(name);
                r.setEventDate(date);
                r.setEvaluatorName(evaluator);
                r.setBatchNumber(batchNo);
                r.setPosition(pos);

                list.add(r);
            }
        }
        return list;
    }
 // DELETE Interbatch Result
    public void deleteInterbatchResult(int resultId) throws SQLException {
        String sql = "DELETE FROM interbatch_results WHERE result_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            ps.executeUpdate();
        }
    }


}
