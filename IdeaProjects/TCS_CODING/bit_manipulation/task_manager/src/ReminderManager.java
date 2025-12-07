import java.util.HashMap;
import java.util.Map;

public class ReminderManager {
    private Map<Integer, Reminder> map = new HashMap<>();
    private int nextId = 1;

    public int addReminder(Reminder r){
        if(r == null) return -1;
        int id = nextId++;
        map.put(id, r);
        return id;
    }

    public Reminder removeReminder(int id) {
        if (map.containsKey(id)) {
            Reminder removed = map.remove(id);
            return removed;
        }
        return null;
    }

    public Reminder getReminder(int id){
        return map.get(id);
    }
}
