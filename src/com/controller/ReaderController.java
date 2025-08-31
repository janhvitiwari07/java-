package com.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import com.model.Reader;
import com.service.ReaderService;

public class ReaderController {

    Scanner sc = new Scanner(System.in);
    ReaderService service = new ReaderService();

    public void readerMenu() throws SQLException {
        boolean readerLoop = true; 
        while (readerLoop) {
            System.out.println("\n=========== ROUND READER EVENT SECTION ================");
            System.out.println("1. ADD EVENT RESULT");
            System.out.println("2. VIEW DETAILES");
            System.out.println("3. UPDATE DETAILES");
            System.out.println("4. DELETE DETAILES");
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
                    String eventDateInput = sc.nextLine();
                    LocalDate eventDate = LocalDate.parse(eventDateInput);

                    System.out.print("ENTER EVALUATOR NAME: ");
                    String evaluatorName = sc.nextLine();

                    System.out.print("ENTER BATCH NUMBER: ");
                    int batchNumber = Integer.parseInt(sc.nextLine());

                    System.out.print("ENTER POSITION: ");
                    int position = Integer.parseInt(sc.nextLine());

                    Reader reader = new Reader(resultId, eventName, eventDate, evaluatorName, batchNumber, position);
                    service.addReader(reader);

                    System.out.println("EVENT RESULT ADDED SUCCESSFULLY!");
                    break;

                case 2:
                    List<Reader> list = service.getAllReaders();
                    for (Reader r : list) {
                        System.out.println(r);
                    }
                    break;
                    
                case 3:
                	System.out.print("Enter Result ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Event Name: ");
                    String eventName1 = sc.nextLine();

                    System.out.print("Enter Event Date (yyyy-mm-dd): ");
                    LocalDate eventDate1 = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Evaluator Name: ");
                    String evaluatorName1 = sc.nextLine();

                    System.out.print("Enter Batch Number: ");
                    int batchNumber1 = sc.nextInt();

                    System.out.print("Enter Position: ");
                    int position1 = sc.nextInt();

                    Reader reader1 = new Reader(id, eventName1, eventDate1, evaluatorName1, batchNumber1, position1);
                    
                    service.updateReader(reader1);
                    System.out.print("RESULT UPDATED: ");
                    break;
                case 4:
                    // DELETE Reader
                    System.out.print("Enter Reader ID to delete: ");
                    int delete_id = Integer.parseInt(sc.nextLine().trim());
                    service.deleteReader(delete_id);
                    System.out.println("Reader deleted successfully!");
                    break;
                case 5:
                    System.out.println("Exiting Reader Section...");
                    readerLoop = false; // loop break, main menu pe wapas jayega
                    break;
                default:
                    System.out.println("Invalid choice!");

            }
        }
    }
}
