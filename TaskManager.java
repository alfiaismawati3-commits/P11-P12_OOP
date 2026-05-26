import java.util.ArrayList;
import java.util.List;

public class TaskManager {
<<<<<<< HEAD

    private List<Task> taskList =
            new ArrayList<>();

    // CREATE
    public void addTask(Task task){

        taskList.add(task);

        System.out.println(
                "Task added successfully!"
        );

    }

=======
    private List<Task> taskList = new ArrayList<>();

    public void viewAllTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return; 
        }

        for (Task t : taskList) {
            System.out.println(t.toString());
        }
    }
>>>>>>> origin/feature/viewAll
}