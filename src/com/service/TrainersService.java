package com.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import com.dao.TrainersDao;
import com.model.Trainers;

public class TrainersService {
	private TrainersDao dao=new TrainersDao();
	
	public void addTrainers(Trainers tr) throws SQLException {
		dao.addTrainers(tr);
	}
	public List<Trainers> getAllTrainers() throws SQLException{
		return dao.getAllTrainers();
	}
	
	
	public List<Trainers> getAllTrainersByDob(LocalDate dob) throws SQLException {
		return dao.getAllTrainersByDob(dob);
	}
	public void updateTrainer(Trainers trainer) {
        dao.updateTrainer(trainer);
    }
	public void deleteTrainer(int trainerId) throws SQLException {
	    dao.deleteTrainer(trainerId);
	}

}
