import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Task {
    public Task(String taskName, String taskLocation, String taskType, LocalDateTime taskDeadLine, List<String> taskAssignedMembers, ReminderManager ReminderManager) {
        this.taskName = taskName;
        this.taskLocation = taskLocation;
        this.taskType = taskType;
        this.taskDeadLine = taskDeadLine;
        this.taskAssignedMembers = taskAssignedMembers == null ? new ArrayList<>() : taskAssignedMembers;
        this.reminderManager = ReminderManager;
    }

    private String taskName;
    private String taskLocation;
    private LocalDateTime taskDeadLine;
    private List<String> taskAssignedMembers;
    private String taskType;

    private ReminderManager reminderManager;
    private List<Integer> reminderIds = new ArrayList<>();


    public int addReminderToTasks(Reminder r) {
        int id = reminderManager.addReminder(r);
        if (id == -1) return -1;
        reminderIds.add(id);
        return id;
    }

    public boolean markAsDone(int id) {
        if (!reminderIds.contains(id)) return false;
        Reminder r = reminderManager.getReminder(id);
        if (r == null) return false;
        r.markAsDone();
        System.out.println("Reminder with ID " + id + " marked as done.✅");
        return true;
    }

    public List<Integer> getReminderIds() {
        return new ArrayList<>(reminderIds);
    }

    public boolean cancelReminderInTasks(int id) {
        if (!reminderIds.contains(id)) return false;
        Reminder removed = reminderManager.removeReminder(id);
        if (removed == null) return false;
        reminderIds.remove(Integer.valueOf(id));
        System.out.println("Reminder with ID " + id + " marked as cancelled.☑️");
        return true;
    }

    public void printDetails(){
        System.out.println("=== Task Details ===");
        System.out.println("Task name: " + taskName);
        System.out.println("Task type: " + taskType);
        System.out.println("Task location: " + taskLocation);
        System.out.println("Task deadline: " + taskDeadLine);
        System.out.println("Assigned members: " + taskAssignedMembers);

        System.out.println("Reminders: ");
        for(int id: reminderIds){
            Reminder r = reminderManager.getReminder(id);
            if(r!=null){
                System.out.println("    Reminder id: " + id);
                System.out.println("    Message: " + r.getMessage());
                System.out.println("    Time: " + r.getTime());
                System.out.println("    Alert level: " + r.getReminderAlertLevel());
                System.out.println("    Status : " + r.isDone());
            }
        }
        System.out.println("====================");
    }
}
