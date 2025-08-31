package com.controller;

import java.sql.SQLException;
import java.util.Scanner;

public class MainController {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);

        // Controller objects
        StudentController studentController = new StudentController();
        TrainersController trainersController = new TrainersController();
        GuestController guestController = new GuestController();
        ReaderController readerController = new ReaderController();
        InterbatchResultController interbatchController = new InterbatchResultController();

        boolean mainLoop = true;

        while (mainLoop) {
            System.out.println("\n=========== WELCOME TO INFOBEANS MANAGEMENT SYSTEM ================");
            System.out.println("============================= MAIN MENU ==============================");
            System.out.println("1. Student Section");
            System.out.println("2. Guest Section");
            System.out.println("3. Reader Section");
            System.out.println("4. Trainer Section");
            System.out.println("5. Interbatch Event Section");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    studentController.studentMenu(); // Student section
                    break;
                case 2:
                    guestController.guestMenu(); // Guest section
                    break;
                case 3:
                    readerController.readerMenu(); // Reader section
                    break;
                case 4:
                    trainersController.trainersMenu(); // Trainer section
                    break;
                case 5:
                    interbatchController.interbatchMenu(); // Interbatch section
                    break;
                case 6:
                    System.out.println("Exiting InfoBeans Management System...");
                    mainLoop = false; // exit main menu
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1-6.");
            }
        }
    }
}
