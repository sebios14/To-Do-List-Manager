/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package todolist;

/**
 *
 * @author Admin
 */
public class ToDoList {

    private class TaskNode {
        String title;
        TaskNode next;

        TaskNode(String title) {
            this.title = title;
            this.next = null;
        }
    }

    private TaskNode head;

    // Add a task to the end
    public void addTask(String title) {
        TaskNode newNode = new TaskNode(title);
        if (head == null) {
            head = newNode;
        } else {
            TaskNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Delete a task by title
    public void deleteTask(String title) {
        if (head == null) return;

        if (head.title.equals(title)) {
            head = head.next;
            return;
        }

        TaskNode current = head;
        while (current.next != null && !current.next.title.equals(title)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // View all tasks
    public void printTasks() {
        if (head == null) {
            System.out.println("No tasks found.");
            return;
        }
        TaskNode current = head;
        while (current != null) {
            System.out.println("- " + current.title);
            current = current.next;
        }
    }

    // Search for a task
    public boolean contains(String title) {
        TaskNode current = head;
        while (current != null) {
            if (current.title.equals(title)) return true;
            current = current.next;
        }
        return false;
    }
}

    
    

