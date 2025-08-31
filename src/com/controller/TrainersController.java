package com.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.model.Trainers;
import com.service.TrainersService;

public class TrainersController {
    Scanner sc = new Scanner(System.in);
    TrainersService service = new TrainersService();

    public void trainersMenu() throws SQLException {
        boolean trainersLoop = true; // loop flag


			
			while(trainersLoop) {
				System.out.println("\n===========TRAINERS SECTION================");
				System.out.println("1.ADD TRAINERS");
				System.out.println("2.VIEW TRAINERS DETAILS");
				System.out.println("3.VIEW TRAINERS DETAILS By current dob...");
				System.out.println("4.UPDATE TRAINERS: ");
				System.out.println("5.DELETE TRAINERS: ");
				System.out.println("EXIT: ");

				System.out.println("ENTER YOUR CHOICE : ");
				int choice =sc.nextInt();
				sc.nextLine();
				
				switch(choice) {
				case 1:
					System.out.println("ENTER ID: ");	
					int id=Integer.parseInt(sc.nextLine());					
					System.out.println("ENTER NAME: ");
					String name=sc.nextLine();
					System.out.println("ENTER YOUR DOB (yyyy-MM-dd): ");
					String dobInput = sc.nextLine();
					LocalDate dob = LocalDate.parse(dobInput);

					System.out.println("ADD SUBJECT");
					String sub=sc.nextLine();
					Trainers obj=new Trainers(id,name,dob,sub);
					service.addTrainers(obj);
					System.out.println("TRAINER ADDED SUCCESSFULLY");

					break;
				case 2:
					List<Trainers>list=service.getAllTrainers();
						for(Trainers t:list) {
							System.out.println(t);
						}
						break;
						
				case 3:
				    System.out.print("ENTER DOB TO CHECK WHOSE BIRTHDAY (yyyy-MM-dd): ");
				    String dobInput1 = sc.nextLine();
				    LocalDate dob1 = LocalDate.parse(dobInput1);

				    List<Trainers> list1 = service.getAllTrainersByDob(dob1);

				    if (list1.isEmpty()) {
				        System.out.println("No birthdays found for this date.");
				    } else {
				        System.out.println("Birthdays on " + dob1.getDayOfMonth() + "-" + dob1.getMonthValue() + ":");
				        for (Trainers t1 : list1) {
				            System.out.println("|"+t1 +"|");
				        }
				    }
				    break;
				case 4:
                    System.out.print("Enter Trainer ID to update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter NAME: ");
                    String updateName = sc.nextLine();

                    System.out.print("Enter DOB (yyyy-mm-dd): ");
                    LocalDate updateDob = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter SUBJECT: ");
                    String updateSubject = sc.nextLine();

                    Trainers updateTrainer = new Trainers(updateId, updateName, updateDob, updateSubject);
                    service.updateTrainer(updateTrainer);
                    System.out.println("TRAINER UPDATED SUCCESSFULLY!");
                    break;
				case 5:
				    System.out.print("Enter Trainer ID to delete: ");
				    int deleteId = Integer.parseInt(sc.nextLine());
				    service.deleteTrainer(deleteId);
				    System.out.println("Trainer deleted successfully!");
				    break;
                case 6:
                    System.out.println("Exiting Trainers Section...");
                    trainersLoop = false; // loop break, main menu pe wapas jayega
                    break; 
		        default:
		            System.out.println("Invalid choice!");


						}
		}
	}
}
	