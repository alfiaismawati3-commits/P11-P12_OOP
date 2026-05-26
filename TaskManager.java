import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private List<Task> taskList =
            new ArrayList<>();

    // CREATE
    public void addTask(Task task){

        taskList.add(task);

        System.out.println(
                "Task added successfully!"
        );

    }

}