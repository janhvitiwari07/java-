package com.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.model.InterbatchResult;
import com.service.InterbatchService;

public class InterbatchResultController {
    Scanner sc = new Scanner(System.in);
    InterbatchService service = new InterbatchService();

    public void interbatchMenu() throws SQLException {
        boolean interbatchLoop = true;
        while (interbatchLoop) {
            System.out.println("\n=========== INTERBATCH COMPETITION EVENT SECTION ================");
            System.out.println("1. ADD EVENT RESULT");
            System.out.println("2. UPDATE EVENT: ");
            System.out.println("3. VIEW EVENT DETAILS: ");
            System.out.println("4.DELETE EVENT : ");
            System.out.println("5.EXIT: ");

            System.out.print("ENTER YOUR CHOICE: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ENTER RESULT ID: ");
                    int resultId = Integer.parseInt(sc.nextLine());

                    System.out.print("ENTER EVENT NAME: ");
                    String eventName = sc.nextLine();

                    System.out.print("ENTER EVENT DATE (yyyy-MM-dd): ");
                    LocalDate eventDate = LocalDate.parse(sc.nextLine());

                    System.out.print("ENTER EVALUATOR NAME: ");
                    String evaluatorName = sc.nextLine();

                    System.out.print("ENTER BATCH NUMBER: ");
                    int batchNumber = Integer.parseInt(sc.nextLine());

                    System.out.print("ENTER POSITION: ");
                    int position = Integer.parseInt(sc.nextLine());

                    // Model object create
                    InterbatchResult result = new InterbatchResult();
                    result.setResultId(resultId);
                    result.setEventName(eventName);
                    result.setEventDate(eventDate); // LocalDate
                    result.setEvaluatorName(evaluatorName);
                    result.setBatchNumber(batchNumber);
                    result.setPosition(position);

                    // Service call
                    service.addInterbatchResult(result);

                    System.out.println("INTERBATCH EVENT RESULT ADDED SUCCESSFULLY!");
                    break;

                case 2:
                    System.out.print("Enter Result ID to update: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Event Name: ");
                    String eventName1 = sc.nextLine();

                    System.out.print("Enter Event Date (yyyy-MM-dd): ");
                    LocalDate eventDate1 = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Evaluator Name: ");
                    String evaluator = sc.nextLine();

                    System.out.print("Enter Batch Number: ");
                    int batchNo = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Position: ");
                    int position1 = Integer.parseInt(sc.nextLine());

                    InterbatchResult result1 = new InterbatchResult();
                    result1.setResultId(id);
                    result1.setEventName(eventName1);
                    result1.setEventDate(eventDate1);
                    result1.setEvaluatorName(evaluator);
                    result1.setBatchNumber(batchNo);
                    result1.setPosition(position1);

                    service.updateResult(result1);
                    System.out.println("RESULT UPDATED SUCCESSFULLY!");
                    break;      
                case 3:
                    List<InterbatchResult> list = service.getAllResults();
                    if (list.isEmpty()) {
                        System.out.println("No results found!");
                    } else {
                        for (InterbatchResult r : list) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Result ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    service.deleteInterbatchResult(deleteId);
                    System.out.println("Result deleted successfully!");
                    break;
                case 5:
                    System.out.println("Exiting Interbatch Section...");
                    interbatchLoop = false; 
                    break;

                default:
                    System.out.println("Invalid choice!");

            }
        }
    }
}
