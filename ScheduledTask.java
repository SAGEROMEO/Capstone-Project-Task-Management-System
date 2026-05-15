import java.io.PrintStream;

public sealed class ScheduledTask extends Task implements Prioritizable permits TaskManager {
    public ScheduledTask(int id, String description, String dueDate, int priority) {
        super(id, description, priority, dueDate);
    }

    public ScheduledTask() {
    }

    public int getPriorityLevel() {
        return this.getPriority();
    }

    public void displayDetails() {
        PrintStream var10000 = System.out;
        String var10001 = String.valueOf(this);
        var10000.println("[ScheduledTask] " + var10001 + " | Due: " + this.getDueDate());
    }
}