public final class SimpleTask extends Task {
    public SimpleTask(int id, String description, int priority, String dueDate) {
        super(id, description, priority, dueDate);
    }

    public void displayDetails() {
        System.out.println("[SimpleTask] " + String.valueOf(this));
    }
}