package Astronaut_Daily_Schedule_Organizer;

import java.util.ArrayList;
import java.util.List;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks = new ArrayList<>();
    private ConflictNotifier observer;

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        if (instance == null) instance = new ScheduleManager();
        return instance;
    }

    public void setObserver(ConflictNotifier observer) {
        this.observer = observer;
    }

    public void addTask(Task task) {
        tasks.add(task);
        if (observer != null) observer.checkConflict(tasks);
    }

    public void removeTask(String description) {
        tasks.removeIf(t -> t.getDescription().equalsIgnoreCase(description));
        System.out.println("Task removed if it existed.");
    }

    public void markTaskCompleted(String description) {
        for (Task t : tasks) {
            if (t.getDescription().equalsIgnoreCase(description)) {
                t.markCompleted();
                System.out.println("Task marked as completed.");
                return;
            }
        }
        System.out.println("Task not found.");
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    // New: View tasks filtered by priority
    public void viewTasksByPriority(String priority) {
        boolean found = false;
        for (Task t : tasks) {
            if (t.getPriority().equalsIgnoreCase(priority)) {
                System.out.println(t);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tasks with priority: " + priority);
        }
    }

    public void editTask(String description, String newDesc, String newStart, String newEnd, String newPriority) {
        for (Task t : tasks) {
            if (t.getDescription().equalsIgnoreCase(description)) {
                t.setDescription(newDesc);
                t.setStartTime(newStart);
                t.setEndTime(newEnd);
                t.setPriority(newPriority);
                System.out.println("Task updated successfully!");
                if (observer != null) observer.checkConflict(tasks);
                return;
            }
        }
        System.out.println("Task not found.");
    }
}
