import java.time.LocalDateTime;

public class Reminder {
    private String message;
    private LocalDateTime time;
    private int reminderAlertLevel;
    private boolean done;

    public Reminder(String message, LocalDateTime time, int reminderAlertLevel, boolean done){
        this.done = done;
        this.message = message;
        this.time = time;
        this.reminderAlertLevel = reminderAlertLevel;
    }

    public String getMessage(){
        return message;
    }

    public LocalDateTime getTime(){
        return time;
    }
    public void reSchedule(LocalDateTime newTime){
        if(newTime!=null){
            this.time = newTime;
        }
    }

    public void markAsDone(){
        this.done = true;
    }

    public void updatedMessage(String updatedMessage){
        if (updatedMessage!= null && !updatedMessage.isEmpty()) {
            this.message = updatedMessage;
            System.out.println("Message Updated");
        }
        else {
            System.out.println("Invalid message try again");
        }
    }

    public boolean isDone(){
        return done;
    }

    public int getReminderAlertLevel(){
        return reminderAlertLevel;
    }

    public void cancel(){
        this.done = false;
    }

}
