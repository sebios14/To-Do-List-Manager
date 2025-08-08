/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Main {
private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            displayMenu();
            int choice = getIntegerInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    deleteTask();
                    break;
                case 3:
                    viewTasks();
                    break;
                case 4:
                    searchTask();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
        System.out.println("Exiting...");
    }

    private static void displayMenu() {
        System.out.println("\nTask Management System");
        System.out.println("1. Add task");
        System.out.println("2. Delete task");
        System.out.println("3. View all tasks");
        System.out.println("4. Search for a task");
        System.out.println("5. Exit");
    }

    private static void addTask() {
        System.out.print("Enter task description: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    private static void deleteTask() {
        viewTasks();
        if (tasks.isEmpty()) {
            return;
        }
        int index = getIntegerInput("Enter the number of the task to delete: ");
        if (index >= 1 && index <= tasks.size()) {
            tasks.remove(index - 1);
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to display.");
            return;
        }
        System.out.println("\nTasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void searchTask() {
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine();
        boolean found = false;
        for (String task : tasks) {
            if (task.toLowerCase().contains(searchTerm.toLowerCase())) {
                System.out.println("Found task: " + task);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tasks found matching the search term.");
        }
    }

    // Helper function to handle integer input and error checking.
    private static int getIntegerInput(String prompt) {
        int input;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return input;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next(); // Consume invalid input
            }
        }
    }
}
   
