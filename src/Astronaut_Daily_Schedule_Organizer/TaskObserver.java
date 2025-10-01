package Astronaut_Daily_Schedule_Organizer;

public interface TaskObserver {
    void notifyConflict(Task newTask, Task existingTask);
}
