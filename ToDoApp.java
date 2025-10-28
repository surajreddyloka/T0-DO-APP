import java.util.ArrayList;
import java.util.Scanner;

class ToDoList {
    private ArrayList<String> tasks;
    private ArrayList<Boolean> status;

    public ToDoList() {
        tasks = new ArrayList<>();
        status = new ArrayList<>();
    }

    public void addTask(String task) {
        tasks.add(task);
        status.add(false);
        System.out.println("Task added: " + task);
    }

    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            System.out.println("Task deleted: " + tasks.get(index));
            tasks.remove(index);
            status.remove(index);
        } else {
            System.out.println("Invalid task index!");
        }
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("\nYour To-Do List:");
        for (int i = 0; i < tasks.size(); i++) {
            String completed = status.get(i) ? "[✔]" : "[ ]";
            System.out.println((i + 1) + ". " + completed + " " + tasks.get(i));
        }
    }

    public void markTaskComplete(int index) {
        if (index >= 0 && index < tasks.size()) {
            status.set(index, true);
            System.out.println("Task marked as complete: " + tasks.get(index));
        } else {
            System.out.println("Invalid task index!");
        }
    }
}

public class ToDoApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoList todo = new ToDoList();
        int choice;

        do {
            System.out.println("\n--- To-Do List Menu ---");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Mark Task as Complete");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String task = sc.nextLine();
                    todo.addTask(task);
                    break;
                case 2:
                    todo.displayTasks();
                    System.out.print("Enter task number to delete: ");
                    int delIndex = sc.nextInt() - 1;
                    todo.deleteTask(delIndex);
                    break;
                case 3:
                    todo.displayTasks();
                    break;
                case 4:
                    todo.displayTasks();
                    System.out.print("Enter task number to mark complete: ");
                    int compIndex = sc.nextInt() - 1;
                    todo.markTaskComplete(compIndex);
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);

        sc.close();
    }
}
