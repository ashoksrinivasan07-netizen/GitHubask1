//SkillMe Task 1 (Task Management System)
package GitHubask1;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;

class Task {
    private int id;
    private String title;
    private String priority;
    private boolean completed;

    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}

class TaskList {
    List<Task> tsk = new ArrayList<>();
    int nextId = 1;

    public void addTask(String title, String priority) {
        tsk.add(new Task(nextId, title, priority));
        System.out.println("Task added Successfully!");
        System.out.println("Your Task Id is : " + nextId);
        nextId++;
    }

    public void listTasks() {
        if (tsk.isEmpty()) {
            System.out.println("*No Task  is Available in the List*");
        } else {
            Collections.sort(tsk, (t1, t2) -> {
                if (t1.isCompleted() == t2.isCompleted()) {
                    return 0;
                }
                if (t1.isCompleted()) {
                    return 1;
                }
                return -1;
            });

        }
        System.out.println("\n=========Task List============");
        for (Task task : tsk) {
            System.out.println("Task Id : " + task.getId());
            System.out.println("Title : " + task.getTitle());
            System.out.println("Priority : " + task.getPriority());

            if (task.isCompleted()) {
                System.out.println("status : " + "[Done]");
            } else {
                System.out.println("Status : " + "[pending]");
            }
            System.out.println("\n------------------------------\n");
        }
    }

    public void completeTask(int id) {
        boolean found = false;
        for (Task task : tsk) {
            if (task.getId() == id) {
                found = true;
            }
            if (task.isCompleted()) {
                System.out.println("This task is already Completed!");
            } else {
                task.setCompleted(true);
            }
            break;
        }
        if (!found) {
            System.out.println("Task Id not found!");

        }
    }
}

public class TaskManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskList taskList = new TaskList();

        int choice;
        do {
            System.out.println("\n==================================");
            System.out.println("       TASK MANAGEMENT SYSTEM        ");
            System.out.println("\n==================================");

            System.out.println("\n1.Add Task");
            System.out.println("\n2.List Task");
            System.out.println("\n3.Complete Task");
            System.out.println("\n4.Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Task title: ");
                    String title = sc.nextLine();

                    System.out.println("Enter task priority (High/Medium/low): ");
                    String priority = sc.nextLine();

                    taskList.addTask(title, priority);
                    break;

                case 2:
                    taskList.listTasks();
                    break;

                case 3:
                    System.out.println("Enter Task Id to complete: ");
                    int id = sc.nextInt();

                    taskList.completeTask(id);
                    break;

                case 4:
                    System.out.println("Thank you for using Task Managemant System.");
                    break;
                default:
                    System.out.println("Invalid choice please try again!");
                    break;
            }
        } while (choice != 4);
        sc.close();
    }
}

