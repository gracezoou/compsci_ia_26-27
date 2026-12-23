package scheduler.model;

import java.time.LocalDate;

public class Task implements Comparable<Task> {
    private String name;
    private String course;
    private TaskType type;
    private LocalDate dueDate;
    private int estMinutes; 
    private int remaining; 

    public Task(String name, String course, TaskType type, LocalDate dueDate, int estMinutes) {
        this.name = name; 
        this.course = course; 
        this.type = type;
        this.dueDate = dueDate;
        this.estMinutes = estMinutes; 
        this.remaining = estMinutes; 
    }

    public boolean isAssessment() {
        return type == TaskType.TEST || type == TaskType.QUIZ;
    }

    public void reduce(int minutes) {
        remaining = remaining - minutes; 
    }

    @Override
    public int compareTo(Task other) {
        if (dueDate.equals(other.dueDate)) {
            return other.estMinutes - estMinutes;
        }
        return dueDate.compareTo(other.dueDate);
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public TaskType getType() {
        return type;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getEstMinutes() {
        return estMinutes;
    }

    public int getRemaining() {
        return remaining;
    }
}
