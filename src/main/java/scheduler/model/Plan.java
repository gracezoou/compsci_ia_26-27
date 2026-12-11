package scheduler.model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Plan {
    private ArrayList<DayPlan> days; 
    private ArrayList<Task> catchUp; 
    private String sheetId; 
    private LocalDateTime builtAt; 

    public Plan(String sheetId, LocalDateTime builtAt) {
        this.sheetId = sheetId; 
        this.builtAt = builtAt; 
        ArrayList<DayPlan> days = new ArrayList<>();
        ArrayList<Task> catchUp = new ArrayList<>();
    }
}
