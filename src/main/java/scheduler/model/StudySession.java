package scheduler.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class StudySession {

    private Task task;
    private LocalDate date;
    private LocalTime start;
    private int minutes;
    private int part;

    public StudySession(Task task, LocalDate date, LocalTime start, int minutes, int part) {
        this.task = task;
        this.date = date;
        this.start = start;
        this.minutes = minutes;
        this.part = part;
    }

    public LocalTime getEnd() {
        return start.plusMinutes(minutes);
    }

    public String toCsvRow() {
        return date + "," + start + "," + getEnd() + "," + task.getName() + "," + task.getCourse() + "," + task.getType() + "," + task.getDueDate() + "," + minutes;
    }

    public Task getTask() {
        return task;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStart() {
        return start;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getPart() {
        return part;
    }

}
