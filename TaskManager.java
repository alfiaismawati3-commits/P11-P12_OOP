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
    public void viewAllTasks() {
        if (taskList.isEmpty()) {
            System.out.println("Pemberitahuan: Belum ada tugas dalam daftar.");
            return;
        }
        
        System.out.println("\n=== DAFTAR TUGAS ===");
        for (Task task : taskList) {
            System.out.println("[" + task.getId() + "] " + task.getTitle());
        }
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