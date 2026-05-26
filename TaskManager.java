import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> taskList;

    public TaskManager() {
        this.taskList = new ArrayList<>();
    }
    public void deleteTask(int taskId) {
        Task task = findTaskById(taskId);
        
        if (task != null) {
            taskList.remove(task);
            System.out.println("Success: Task ID " + taskId + " berhasil dihapus.");
        } else {
            System.out.println("Error: Gagal menghapus, Task ID " + taskId + " tidak ditemukan.");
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