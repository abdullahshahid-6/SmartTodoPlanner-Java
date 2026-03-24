package src.service;

import java.util.ArrayList;
import java.util.List;

import src.model.Task;

public class TaskService {
    private List<Task> tasks;

    public TaskService() {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }
}