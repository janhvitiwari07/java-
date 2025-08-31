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

import com.model.Trainers;

public class TrainersDao {
	private final String URL="jdbc:mysql://localhost:3306/infobeans_event";
	private final String USER="root";
	private final String PASS="root";
	
	private Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL,USER,PASS);
	}
	
	//insert
	public void addTrainers(Trainers tr) throws SQLException {
		String sql="INSERT INTO TRAINERS (trainerId,name,dob,subject) VALUES(?,?,?,?)";
		Connection con=getConnection();
		PreparedStatement ps=con.prepareStatement(sql);
		int id=tr.getTrainerId();
		String name=tr.getName();
		LocalDate dob = tr.getDob();
		String subject=tr.getSubject();
		
		ps.setInt(1, id);
		ps.setString(2, name);
        ps.setDate(3, Date.valueOf(tr.getDob()));
		ps.setString(4, subject);
		ps.executeUpdate();
	}
	//DISPLAY
	public List<Trainers> getAllTrainers() throws SQLException{
		List<Trainers>list=new ArrayList<>();
		String sql= "select*from Trainers";
		Connection con=getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(sql);
		
		while(rs.next()) {
			int id=rs.getInt(1);
			String name=rs.getString(2);
			LocalDate dob = rs.getDate("dob").toLocalDate();
            String subject = rs.getString("subject"); 			
			Trainers t=new Trainers(id,name,dob,subject);
			list.add(t);
		}
		return list;
	}
	
	//Display birthdays
	public List<Trainers> getAllTrainersByDob(LocalDate dob) throws SQLException {
	    List<Trainers> list = new ArrayList<>();

	    // Compare only month & day
	    String sql = "SELECT * FROM trainers WHERE DAY(dob) = ? AND MONTH(dob) = ?";

	    Connection con = getConnection();
	    PreparedStatement ps = con.prepareStatement(sql);
	    ps.setInt(1, dob.getDayOfMonth());  
	    ps.setInt(2, dob.getMonthValue());  

	    ResultSet rs = ps.executeQuery();
	    while (rs.next()) {
	        int id = rs.getInt("trainerId");
	        String name = rs.getString("name");
	        LocalDate dateOfBirth = rs.getDate("dob").toLocalDate();
	        String subject = rs.getString("subject");

	        list.add(new Trainers(id, name, dateOfBirth, subject));
	    }
	    return list;
	}
	public void updateTrainer(Trainers trainer) {
	    String sql = "UPDATE trainers SET name=?, dob=?, subject=? WHERE trainerId=?";
	    try (Connection con = getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, trainer.getName());
	        ps.setDate(2, Date.valueOf(trainer.getDob()));
	        ps.setString(3, trainer.getSubject());
	        ps.setInt(4, trainer.getTrainerId());

	        ps.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	// DELETE Trainer
	public void deleteTrainer(int trainerId) throws SQLException {
	    String sql = "DELETE FROM trainers WHERE trainerId=?";
	    try (Connection con = getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, trainerId);
	        ps.executeUpdate();
	    }
	}


    }



