package src.model;

import java.util.List;

public class WorkUser extends User {

    public WorkUser(String name) {
        super(name);
    }

    @Override
    public void addTask(Task task, List<Task> taskList) {
        taskList.add(task);
        System.out.println("Work Task Added: " + task.getTitle());
    }

    @Override
    public void displayTasks(List<Task> taskList) {
        System.out.println("\nWork Tasks for " + getName());
        taskList.sort((t1, t2) -> t1.getPriority() - t2.getPriority());
        taskList.forEach(System.out::println);
    }
}