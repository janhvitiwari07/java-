package com.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.model.Student;
import com.service.StudentService;

public class StudentController {
    Scanner sc = new Scanner(System.in);
    StudentService service = new StudentService();

    public void studentMenu() throws SQLException {
        boolean studentLoop = true; 
        while (studentLoop) {
            System.out.println("\n===========STUDENTS SECTION================");
            System.out.println("1.ADD STUDENT");
            System.out.println("2.VIEW STUDENT DETAILS");
            System.out.println("3.UPDATE STUDENT");
            System.out.println("4.DELETE STUDENT : ");
            System.out.println("5.serach current dob STUDENT : ");
            System.out.println("6.EXIT: ");
            
            System.out.println("ENTER YOUR CHOICE : ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.println("ENTER ID: ");
                    int id = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("ENTER NAME: ");
                    String name = sc.nextLine().trim();

                    System.out.println("ENTER YOUR DOB (yyyy-MM-dd): ");
                    try {
                        String dobInput = sc.nextLine().trim();
                        LocalDate dob = LocalDate.parse(dobInput);

                        System.out.println("ADD BATCH ID");
                        int batchId = Integer.parseInt(sc.nextLine().trim());

                        Student obj = new Student(id, name, dob, batchId);
                        service.addStudent(obj);
                        System.out.println("STUDENT ADDED SUCCESSFULLY");
                    } catch (Exception e) {
                        System.out.println("Invalid DOB format! Please enter in yyyy-MM-dd format.");
                    }
                    break;
                    
                case 2:
                    List<Student> list = service.getAllStudent();
                    for (Student s : list) {
                        System.out.println(s);   // yaha agar toString override nahi hoga to unreadable output ayega
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter NAME: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter DOB (yyyy-MM-dd): ");
                    try {
                        LocalDate updateDob = LocalDate.parse(sc.nextLine().trim());

                        System.out.print("Enter BATCH ID: ");
                        int updateBatchId = Integer.parseInt(sc.nextLine());

                        Student updateStudent = new Student(updateId, updateName, updateDob, updateBatchId);
                        service.updateStudent(updateStudent);
                        System.out.println("STUDENT UPDATED SUCCESSFULLY!");
                    } catch (Exception e) {
                        System.out.println("Invalid DOB format! Please enter in yyyy-MM-dd format.");
                    }
                    break;

                case 4:  // Delete Student
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    service.deleteStudent(deleteId);
                    System.out.println("Student deleted successfully!");
                    break;
                    
                case 5:
                    try {
                        System.out.print("ENTER DOB TO CHECK WHOSE BIRTHDAY (yyyy-MM-dd): ");
                        String dobInput1 = sc.nextLine().trim();
                        LocalDate dob1 = LocalDate.parse(dobInput1);

                        List<Student> list1 = service.getAllStudentByDob(dob1);

                        if (list1.isEmpty()) {
                            System.out.println("No birthdays found for this date.");
                        } else {
                            System.out.println("Birthdays on " + dob1.getDayOfMonth() + "-" + dob1.getMonthValue() + ":");
                            for (Student t1 : list1) {
                                System.out.println("|" + t1 + "|");
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid DOB format! Please enter in yyyy-MM-dd format.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting Student Section...");
                    studentLoop = false; 
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
