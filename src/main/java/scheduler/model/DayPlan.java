package scheduler.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class DayPlan {
    private LocalDate date; 
    private ArrayList<StudySession> sessions; 

    public DayPlan(LocalDate date) {
        this.date = date; 
        ArrayList<StudySession> session = new ArrayList<>();
    }
    
}
