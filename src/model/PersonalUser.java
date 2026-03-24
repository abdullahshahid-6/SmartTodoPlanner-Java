package src.model;

import java.util.List;

public class PersonalUser extends User {

    public PersonalUser(String name) {
        super(name);
    }

    @Override
    public void addTask(Task task, List<Task> taskList) {
        taskList.add(task);
        System.out.println("Personal Task Added: " + task.getTitle());
    }

    @Override
    public void displayTasks(List<Task> taskList) {
        System.out.println("\nPersonal Tasks for " + getName());
        taskList.sort((t1, t2) -> t1.getDeadline().compareTo(t2.getDeadline()));
        taskList.forEach(System.out::println);
    }
}