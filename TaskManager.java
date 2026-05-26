import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> taskList;

    public TaskManager() {
        this.taskList = new ArrayList<>();
    }
    public void updateTask(int taskId, String newTitle) {
        Task task = findTaskById(taskId);
        
        if (task != null) {
            task.setTitle(newTitle); 
            System.out.println("Success: Task ID " + taskId + " berhasil diperbarui.");
        } else {
            System.out.println("Error: Task dengan ID " + taskId + " tidak ditemukan.");
        }
    }
    private Task findTaskById(int taskId) {
        for (Task task : taskList) {
            if (task.getId() == taskId) {
                return task;
            }
        }
        return null;
    }
}