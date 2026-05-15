
public abstract sealed class Task permits SimpleTask, ScheduledTask {
    private int id;
    private String description;
    private User assignedUser;
    private String dueDate;
    private int priority;
    private boolean completed;

    public Task(int id, String description, int priority, String dueDate) {
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public Task(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public Task() {
    }

    public abstract void displayDetails();

    public void assignUser(User user) {
        assert user != null : "Cannot assign a null user to a task";

        this.assignedUser = user;
    }

    public int getId() {
        return this.id;
    }

    public String getDueDate() {
        return this.dueDate;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getDescription() {
        return this.description;
    }

    public User getAssignedUser() {
        return this.assignedUser;
    }

    public boolean isCompleted() {
        return this.completed;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDescription(String d) {
        this.description = d;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String toString() {
        return "Id: " + this.id + " | Task: " + this.description + " | Priority: " + this.priority + " | Completed: " + this.completed;
    }
}
