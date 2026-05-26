import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> taskList;

    public TaskManager() {
        this.taskList = new ArrayList<>();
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
}