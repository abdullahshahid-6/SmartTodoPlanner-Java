package src.model;

import java.time.LocalDate;

public class Task {
    private String title;
    private LocalDate deadline;
    private int priority; 
    private boolean isComplete;

    public Task(String title, LocalDate deadline, int priority) {
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
        this.isComplete = false;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public void markComplete() {
        isComplete = true;
    }

    public void markPending() {
        isComplete = false;
    }

    @Override
    public String toString() {
        return "[" + (isComplete ? "✓" : "✗") + "] " + title + " | Deadline: " + deadline + " | Priority: " + priority;
    }
}