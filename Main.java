
public class Main {
    public static void main(String[] args) {
        TaskManager<Task> manager = new TaskManager();
        User u1 = new User(1, "Alice");
        User u2 = new User(2, "Bob");
        manager.addUser(u1);
        manager.addUser(u2);
        Task t1 = new SimpleTask(101, "Read notes", 9, "2026-04-25");
        Task t2 = new ScheduledTask(102, "Submit project", "2026-04-20", 1);
        Task t3 = new ScheduledTask(103, "Prepare slides", "2026-04-18", 2);
        Task t4 = new ScheduledTask(104, "Write unit tests", "2026-04-22", 3);
        manager.addTask(t1);
        manager.addTask(t2);
        manager.addTask(t3);
        manager.addTask(t4);
        System.out.println("=== Assigning Tasks ===");

        try {
            manager.assignTask(102, 1);
            manager.assignTask(103, 2);
            manager.assignTask(999, 1);
        } catch (TaskNotFoundException e) {
            System.err.println("Assignment failed: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== All Tasks ===");
        manager.displayTasks();
        System.out.println("=== Sorted by Priority ===");
        manager.displayTasksByPriority();
        System.out.println("=== Grouped by Priority ===");
        manager.displayGroupedByPriority();
        System.out.println("=== Marking task 102 complete ===");

        try {
            manager.completeTask(102);
            manager.completeTask(888);
        } catch (TaskNotFoundException e) {
            System.err.println("Complete failed: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== Partitioned by Completion ===");
        manager.displayPartitionedByCompletion();
        System.out.println("=== Parallel Stream Stats ===");
        System.out.println("Total tasks (parallel count): " + manager.countTasksParallel());
        System.out.println("Total priority weight (parallel sum): " + manager.totalPriorityWeightParallel());
        System.out.println();
        System.out.println("=== Tasks with Priority > 5 ===");
        manager.filterTasksByPriorityLevel(5);
        System.out.println("=== Export / Import ===");
        String exportPath = "tasks_export.txt";
        manager.exportTasksToFile(exportPath);
        manager.importTasksFromFile(exportPath);
        manager.importTasksFromFile("nonexistent.txt");
    }
}
