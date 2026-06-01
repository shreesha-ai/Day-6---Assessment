package com.day6assessment;

import com.day6assessment.dao.BugDAO;
import com.day6assessment.exceptions.EmptyTitleException;
import com.day6assessment.exceptions.InvalidSeverityException;
import com.day6assessment.models.Bug;
import com.day6assessment.models.Task;
import com.day6assessment.services.IssueService;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();
        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println("\n===== Bug Tracker Menu =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Title: ");
                        String bugTitle = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Enter Severity (Low/Medium/High): ");
                        String severity = sc.nextLine();

                        Bug bug = new Bug(
                                0,
                                bugTitle,
                                assignedTo,
                                severity
                        );

                        service.addIssue(bug);
                        dao.insertBug(bug);

                        System.out.println("Bug added successfully!");
                        break;

                    case 2:

                        System.out.print("Enter Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String taskAssignedTo = sc.nextLine();

                        System.out.print("Enter Estimated Hours: ");
                        int hours = sc.nextInt();
                        sc.nextLine();

                        Task task = new Task(
                                0,
                                taskTitle,
                                taskAssignedTo,
                                hours
                        );

                        service.addIssue(task);

                        System.out.println("Task added successfully!");
                        break;

                    case 3:

                        System.out.println("\n===== ALL ISSUES =====");
                        service.displayAllIssues();

                        System.out.println("\n===== BUGS FROM DATABASE =====");
                        dao.getAllBugs();
                        break;

                    case 4:

                        System.out.print("Enter Bug ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String status = sc.nextLine();

                        dao.updateStatus(updateId, status);
                        break;

                    case 5:

                        System.out.print("Enter Bug ID to Delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();

                        dao.deleteBug(deleteId);
                        break;

                    case 6:

                        System.out.println("Exiting Application...");
                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid choice!");

                }

            } catch (EmptyTitleException | InvalidSeverityException e) {

                System.out.println("Validation Error: " + e.getMessage());
                logError(e);

            } catch (Exception e) {

                System.out.println("Unexpected Error: " + e.getMessage());
                logError(e);
            }
        }
    }

    private static void logError(Exception e) {

        try (FileWriter fw = new FileWriter("error.log", true)) {

            fw.write(e.toString() + "\n");

        } catch (IOException ex) {

            System.out.println("Error writing log file.");
        }
    }
}