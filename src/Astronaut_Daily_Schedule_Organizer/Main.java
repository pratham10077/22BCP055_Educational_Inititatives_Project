package Astronaut_Daily_Schedule_Organizer;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScheduleManager manager = ScheduleManager.getInstance();
        manager.setObserver(new ConflictNotifier());

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Astronaut Daily Schedule Organizer ===");

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View All Tasks");
            System.out.println("4. Mark Task Completed");
            System.out.println("5. Edit Task");
            System.out.println("6. View Tasks by Priority");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Start Time (HH:mm): ");
                    String start = sc.nextLine();
                    System.out.print("End Time (HH:mm): ");
                    String end = sc.nextLine();
                    System.out.print("Priority (High/Medium/Low): ");
                    String priority = sc.nextLine();
                    Task newTask = TaskFactory.createTask(desc, start, end, priority);
                    manager.addTask(newTask);
                }

                case 2 -> {
                    System.out.print("Enter description to remove: ");
                    manager.removeTask(sc.nextLine());
                }

                case 3 -> manager.viewTasks();

                case 4 -> {
                    System.out.print("Enter description to mark completed: ");
                    manager.markTaskCompleted(sc.nextLine());
                }

                case 5 -> {  // Edit Task
                    System.out.print("Enter description of task to edit: ");
                    String oldDesc = sc.nextLine();
                    System.out.print("New Description: ");
                    String newDesc = sc.nextLine();
                    System.out.print("New Start Time (HH:mm): ");
                    String newStart = sc.nextLine();
                    System.out.print("New End Time (HH:mm): ");
                    String newEnd = sc.nextLine();
                    System.out.print("New Priority (High/Medium/Low): ");
                    String newPriority = sc.nextLine();
                    manager.editTask(oldDesc, newDesc, newStart, newEnd, newPriority);
                }

                case 6 -> {  // View by Priority
                    System.out.print("Enter priority (High/Medium/Low): ");
                    manager.viewTasksByPriority(sc.nextLine());
                }

                case 7 -> {
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
