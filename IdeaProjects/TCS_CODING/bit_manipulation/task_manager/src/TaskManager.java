import java.util.HashMap;
import java.util.Map;

public class TaskManager {
    private Map<Integer, Task> map = new HashMap<>();
    private int nextId = 1;

    public int addTask(Task t){
        if(t == null) return -1;
        int id = nextId++;
        map.put(id, t);
        return id;
    }

    public Task removeTasks(int id){
        return map.remove(id);
    }

    public Task getTasks(int id){
        return map.get(id);
    }

}
