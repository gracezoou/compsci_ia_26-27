package scheduler.model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class FreeBlock {
    private LocalDate date; 
    private LocalTime start; 
    private LocalTime end; 
    private int used; 

    public FreeBlock(LocalDate date, LocalTime start, LocalTime end) {
        this.date = date; 
        this.start = start; 
        this.end = end; 
        this.used = 0;
    }

    public int minutesLeft() {
        int total = (int) Duration.between(start, end).toMinutes();
        return total - used;
    }

    public LocalTime nextStart() {
        return start.plusMinutes(used);
    }

    public void use(int minutes) {
        used = used + minutes;
    }

    public LocalDate getDate() {
        return date;
    }
}
