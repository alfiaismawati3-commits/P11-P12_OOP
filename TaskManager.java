import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> taskList;

    public TaskManager() {
        this.taskList = new ArrayList<>();
    }

   
    public void addTask(Task newTask) {
        taskList.add(newTask);
        System.out.println("Success: Task \"" + newTask.getTitle() + "\" berhasil ditambahkan.");
    }
}