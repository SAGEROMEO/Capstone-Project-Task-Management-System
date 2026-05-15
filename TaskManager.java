import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.lang.String.*;

public non-sealed class TaskManager<T extends Task> extends ScheduledTask implements TaskFilter {
    private final Map<Integer, T> tasks = new HashMap<>();
    private final Set<User> users = new HashSet<>();

    public TaskManager(int id, String description, String dueDate, int priority) {
        super(id, description, dueDate, priority);
    }

    public TaskManager() {
    }

    public void addUser(User user) {
        assert user != null : "User must not be null";

        this.users.add(user);
    }

    public void addTask(T task) {
        assert task != null : "Task must not be null";

        this.tasks.put(task.getId(), task);
    }

    public void assignTask(int taskId, int userId) throws TaskNotFoundException {
        T task = (T)(this.tasks.get(taskId));
        if (task == null) {
            throw new TaskNotFoundException(taskId);
        } else {
            Optional<User> userOpt = this.users.stream().filter((u) -> u.id() == userId).findFirst();
            if (userOpt.isEmpty()) {
                throw new IllegalArgumentException("User with ID " + userId + " not found.");
            } else {
                task.assignUser((User)userOpt.get());
                System.out.println("Assigned task " + taskId + " to " + ((User)userOpt.get()).name());
            }
        }
    }

    public T getTask(int taskId) throws TaskNotFoundException {
        T task = (T)(this.tasks.get(taskId));
        if (task == null) {
            throw new TaskNotFoundException(taskId);
        } else {
            assert task != null : "Task must not be null after successful lookup";

            return task;
        }
    }

    public void displayTasks() {
        this.tasks.values().forEach((task) -> {
            task.displayDetails();
            if (task.getAssignedUser() != null) {
                System.out.println("  Assigned to: " + task.getAssignedUser().name());
            }

        });
        System.out.println("-------------------");
    }

    public List<T> getTasksSortedByPriority() {
        return this.tasks.values().stream().sorted(Comparator.comparingInt((t) -> {
            int var;
            if (t instanceof Prioritizable p) {
                var = p.getPriorityLevel();
            } else {
                var = Integer.MAX_VALUE;
            }

            return var;
        })).collect(Collectors.toList());
    }

    public void displayTasksByPriority() {
        System.out.println("Tasks sorted by priority:");
        List<T> sorted = this.getTasksSortedByPriority();
        PrintStream sorted1 = System.out;
        Objects.requireNonNull(sorted1);
        sorted.forEach(sorted1::println);
        System.out.println("-------------------");
    }

    public Map<Integer, List<T>> groupTasksByPriority() {
        return (Map)this.tasks.values().stream().collect(Collectors.groupingBy(Task::getPriority));
    }

    public void displayGroupedByPriority() {
        System.out.println("Tasks grouped by priority:");
        Map<Integer, List<T>> grouped = groupTasksByPriority();

        new TreeMap<>(grouped).forEach((priority, taskList) -> {
            System.out.println("  Priority " + priority + ":");
            taskList.forEach(t -> System.out.println("    " + t));
        });
        System.out.println("-------------------");
    }

    public Map<Boolean, List<T>> partitionByCompletion() {
        return (Map)this.tasks.values().stream().collect(Collectors.partitioningBy(Task::isCompleted));
    }

    public void displayPartitionedByCompletion() {
        Map<Boolean, List<T>> partitioned = this.partitionByCompletion();
        System.out.println("Completed tasks:");
        ((List<T>)partitioned.get(true)).forEach((t) -> System.out.println("  " + valueOf(t)));
        System.out.println("Pending tasks:");
        ((List<T>)partitioned.get(false)).forEach((t) -> System.out.println("  " + valueOf(t)));
        System.out.println("-------------------");
    }

    public long countTasksParallel() {
        return this.tasks.values().parallelStream().count();
    }

    public int totalPriorityWeightParallel() {
        return this.tasks.values().parallelStream().mapToInt(Task::getPriority).sum();
    }

    public void filterTasksByPriorityLevel(int threshold) {
        System.out.println("Tasks with priority level > " + threshold + ":");
        Stream stream = this.getTasksSortedByPriority().stream().filter((t) -> t.getPriority() > threshold);
        PrintStream stream2 = System.out;
        Objects.requireNonNull(stream2);
        stream.forEach(stream2::println);
        System.out.println("-------------------");
    }

    public boolean filter(Task task) {
        assert task != null : "Task passed to filter must not be null";

        return task.getPriority() < 5;
    }

    public void exportTasksToFile(String filePath) {
        assert filePath != null && !filePath.isBlank() : "File path must not be null or blank";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for(T task : this.tasks.values()) {
                writer.write(task.toString());
                writer.newLine();
            }

            System.out.println("Tasks exported to: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to export tasks: " + e.getMessage());
        }

    }

    public void importTasksFromFile(String filePath) {
        assert filePath != null && !filePath.isBlank() : "File path must not be null or blank";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("Imported task records:");

            String line;
            while((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (FileNotFoundException var7) {
            System.err.println("Export file not found: " + filePath);
        } catch (IOException e) {
            System.err.println("I/O error while reading file: " + e.getMessage());
        }

    }

    public void completeTask(int taskId) throws TaskNotFoundException {
        T task = (T)(this.tasks.get(taskId));
        if (task == null) {
            throw new TaskNotFoundException(taskId, "Cannot complete task — ID " + taskId + " does not exist.");
        } else {
            assert task != null : "Task must not be null after ID lookup";

            task.setCompleted(true);
            System.out.println("Task " + taskId + " marked as completed.");
        }
    }
}

