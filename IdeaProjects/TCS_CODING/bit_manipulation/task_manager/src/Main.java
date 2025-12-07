import java.time.LocalDateTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        ReminderManager rm = new ReminderManager();
        TaskManager tm = new TaskManager();

        Task task = new Task(
                "Finish OOP Project",
                "Home",
                "Work",
                LocalDateTime.now().plusDays(1),
                Arrays.asList("Aditya", "Vivek"),
                rm
        );

        int taskId = tm.addTask(task);

        // Add some reminders
        Reminder r1 = new Reminder("Start writing code", LocalDateTime.now().plusHours(2), 1, false);
        Reminder r2 = new Reminder("Upload to GitHub", LocalDateTime.now().plusHours(5), 2, false);

        int r1Id = task.addReminderToTasks(r1);
        int r2Id = task.addReminderToTasks(r2);

        // Print initial details
        task.printDetails();
        System.out.println();
        // Mark one reminder done
        task.markAsDone(r1Id);
        System.out.println();
        // Cancel second reminder
        task.cancelReminderInTasks(r2Id);
        System.out.println();
        // Print updated details
        task.printDetails();
    }
}
