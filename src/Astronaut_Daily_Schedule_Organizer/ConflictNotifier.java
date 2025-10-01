package Astronaut_Daily_Schedule_Organizer;

import java.util.List;

public class ConflictNotifier {

    // Method to check if any tasks conflict in their time range
    public void checkConflict(List<Task> tasks) {
        for (int i = 0; i < tasks.size(); i++) {
            for (int j = i + 1; j < tasks.size(); j++) {
                Task t1 = tasks.get(i);
                Task t2 = tasks.get(j);

                if (isOverlap(t1, t2)) {
                    System.out.println("⚠ Conflict detected: \"" + t1.getDescription() +
                            "\" overlaps with \"" + t2.getDescription() + "\"");
                }
            }
        }
    }

    // Helper method to determine overlap of two tasks
    private boolean isOverlap(Task t1, Task t2) {
        return t1.getStartTime().compareTo(t2.getEndTime()) < 0 &&
                t2.getStartTime().compareTo(t1.getEndTime()) < 0;
    }
}
