package src;

import src.model.*;
import src.service.TaskService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TaskService service = new TaskService();

        User personal = new PersonalUser("Ali");
        User work = new WorkUser("Sara");

        Task t1 = new Task("Buy groceries", LocalDate.of(2026, 3, 25), 2);
        Task t2 = new Task("Finish report", LocalDate.of(2026, 3, 24), 1);
        Task t3 = new Task("Plan trip", LocalDate.of(2026, 3, 30), 3);

        personal.addTask(t1, service.getTasks());
        work.addTask(t2, service.getTasks());
        personal.addTask(t3, service.getTasks());

        personal.displayTasks(service.getTasks());
        work.displayTasks(service.getTasks());
    }
}