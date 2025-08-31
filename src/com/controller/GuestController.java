package com.controller;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.model.Guest;
import com.service.GuestService;
public class GuestController {
    Scanner sc = new Scanner(System.in);
    GuestService service = new GuestService();

    public void guestMenu() throws SQLException {
    	boolean guestLoop = true; 
        while (guestLoop ) {
            System.out.println("\n===========GUEST SECTION================");
            System.out.println("1.ADD GUEST");
            System.out.println("2.VIEW GUEST DETAILS");
            System.out.println("3.UPDATE GUEST: ");
            System.out.println("4.DELETE GUEST: ");
            System.out.println("5.EXIT: ");

            System.out.println("ENTER YOUR CHOICE : ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.println("ENTER ID: ");
                    int id = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("ENTER NAME: ");
                    String name = sc.nextLine().trim();

                    System.out.println("ENTER YOUR JOB ROLE: ");
                    String job = sc.nextLine();

                    System.out.println("ENTER YOUR BATCH ID: ");
                    int batchId = Integer.parseInt(sc.nextLine());

                    System.out.println("ENTER TOPIC TO TEACH: ");
                    String topic = sc.nextLine();

                    System.out.println("ENTER DATE (yyyy-MM-dd): ");
                    LocalDate localDate = LocalDate.parse(sc.nextLine().trim());
                    Date date = Date.valueOf(localDate);

                    Guest obj = new Guest(id, name, job, batchId, topic, date);
                    service.addGuest(obj);
                    System.out.println("GUEST ADDED SUCCESSFULLY");
                    break;
                    
                case 2:
                	List<Guest> list=service.getAllGuest();
                	for(Guest g:list) {
                		System.out.println(g);
                	}
                	break;
                case 3:
                    System.out.print("Enter Guest ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter NAME: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter JOB ROLE: ");
                    String updateJob = sc.nextLine();

                    System.out.print("Enter BATCH ID: ");
                    int updateBatch = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter TOPIC: ");
                    String updateTopic = sc.nextLine();

                    System.out.print("Enter DATE (yyyy-MM-dd): ");
                    Date updateDate = Date.valueOf(sc.nextLine());

                    Guest updateGuest = new Guest(updateId, updateName, updateJob, updateBatch, updateTopic, updateDate);
                    service.updateGuest(updateGuest);
                    System.out.println("GUEST UPDATED SUCCESSFULLY!");
                    break;
                case 4:  // Delete Guest
                    System.out.print("Enter Guest ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    service.deleteGuest(deleteId);
                    System.out.println("Guest deleted successfully!");
                    break;
                case 5:
                    System.out.println("Exiting Guest Section...");
                    guestLoop = false; 
                    break;

                default:
                    System.out.println("Invalid choice!");

            }
        }
    }
}
