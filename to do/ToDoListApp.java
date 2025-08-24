import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListApp {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static int taskCounter = 1;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Edit Task");
            System.out.println("5. Delete Task");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewTasks();
                case 3 -> completeTask();
                case 4 -> editTask();
                case 5 -> deleteTask();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 6);
    }

    private static void addTask() {
        System.out.print("Enter task description: ");
        String desc = sc.nextLine();
        Task task = new Task(taskCounter++, desc);
        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            System.out.println("\nYour Tasks:");
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    private static void completeTask() {
        System.out.print("Enter Task ID to mark as completed: ");
        int id = sc.nextInt();
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markCompleted();
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    private static void editTask() {
        System.out.print("Enter Task ID to edit: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Task t : tasks) {
            if (t.getId() == id) {
                System.out.print("Enter new description: ");
                String newDesc = sc.nextLine();
                t.setDescription(newDesc);
                System.out.println("Task updated successfully!");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    private static void deleteTask() {
        System.out.print("Enter Task ID to delete: ");
        int id = sc.nextInt();
        tasks.removeIf(t -> t.getId() == id);
        System.out.println("Task deleted successfully!");
    }
}