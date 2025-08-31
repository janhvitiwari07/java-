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

import com.model.Student;
import com.model.Trainers;

public class StudentDao {
    private final String URL = "jdbc:mysql://localhost:3306/infobeans_event";
    private final String USER = "root";
    private final String PASS = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Insert student
    public void addStudent(Student st) throws SQLException {
        String sql = "INSERT INTO students (student_id, name, dob, batch_id) VALUES (?, ?, ?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, st.getStudentId());
        ps.setString(2, st.getName());
        ps.setDate(3, Date.valueOf(st.getDob())); 
        ps.setInt(4, st.getBatchId());

        ps.executeUpdate();
    }
    //DISPLay
    public List<Student> getAllStudent() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("student_id");
            String name = rs.getString("name");
            LocalDate dob = rs.getDate("dob").toLocalDate();
            int batchId = rs.getInt("batch_id");

            Student t = new Student(id, name, dob, batchId);
            list.add(t);
        }
        return list;
    }
    // UPDATE Student
    public void updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, dob=?, batch_id=? WHERE student_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setDate(2, Date.valueOf(student.getDob()));
            ps.setInt(3, student.getBatchId());
            ps.setInt(4, student.getStudentId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // DELETE Student
    public void deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudentByDob(LocalDate dob) throws SQLException {
	    List<Student> list = new ArrayList<>();

	    // Compare only month & day
	    String sql = "SELECT * FROM students WHERE DAY(dob) = ? AND MONTH(dob) = ?";

	    Connection con = getConnection();
	    PreparedStatement ps = con.prepareStatement(sql);
	    ps.setInt(1, dob.getDayOfMonth());  
	    ps.setInt(2, dob.getMonthValue());  

	    ResultSet rs = ps.executeQuery();
	    while (rs.next()) {
	        int id = rs.getInt("student_id");
	        String name = rs.getString("name");
            LocalDate dob1 = rs.getDate("dob").toLocalDate();
            int batchId = rs.getInt("batch_id");

	        list.add(new Student(id, name, dob1, batchId));
	    }
	    return list;
	}

}
