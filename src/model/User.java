package src.model;

import java.util.List;

public abstract class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void addTask(Task task, List<Task> taskList);

    public abstract void displayTasks(List<Task> taskList);
}