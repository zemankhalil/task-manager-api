import java.util.*;

class Task {
    int id;
    String title;
    boolean completed;

    Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public String toString() {
        return id + ": " + title + " [" + (completed ? "Done" : "Pending") + "]";
    }
}

public class TaskManager {
    static Map<Integer, Task> tasks = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);
    static int counter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: addTask(); break;
                case 2: viewTasks(); break;
                case 3: completeTask(); break;
                case 4: deleteTask(); break;
                default: return;
            }
        }
    }

    static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        tasks.put(counter, new Task(counter, title));
        counter++;
        System.out.println("Task added.");
    }

    static void viewTasks() {
        for (Task t : tasks.values()) {
            System.out.println(t);
        }
    }

    static void completeTask() {
        System.out.print("Enter task ID: ");
        int id = scanner.nextInt();
        if (tasks.containsKey(id)) {
            tasks.get(id).completed = true;
            System.out.println("Task completed.");
        }
    }

    static void deleteTask() {
        System.out.print("Enter task ID: ");
        int id = scanner.nextInt();
        tasks.remove(id);
        System.out.println("Task deleted.");
    }
}
