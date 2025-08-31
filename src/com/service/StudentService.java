package com.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import com.dao.StudentDao;
import com.model.Student;

public class StudentService {
	private StudentDao dao=new StudentDao();
	
	public void addStudent(Student st) throws SQLException {
		dao.addStudent(st);
	}
	public List<Student> getAllStudent() throws SQLException{
		return dao.getAllStudent();
	}
	public void updateStudent(Student student) {
        dao.updateStudent(student);
    }
	public void deleteStudent(int studentId) {
        dao.deleteStudent(studentId);
    }

	public List<Student> getAllStudentByDob(LocalDate dob) throws SQLException {
		return dao.getAllStudentByDob(dob);
	}

}
