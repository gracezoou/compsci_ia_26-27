package scheduler.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Plan {

    private ArrayList<DayPlan> days;
    private ArrayList<Task> catchUp;
    private ArrayList<String> warnings; 
    private String sheetId;
    private LocalDateTime builtAt;

    public Plan(String sheetId, LocalDateTime builtAt) {
        this.sheetId = sheetId;
        this.builtAt = builtAt;
        warnings = new ArrayList<>();
        days = new ArrayList<>();
        catchUp = new ArrayList<>();
    }

    public DayPlan getDay(LocalDate date) {
        for (DayPlan d : days) {
            if (d.getDate().equals(date)) {
                return d;
            }
        }
        return null;
    }

    public void addSession(StudySession s) {
        DayPlan day = getDay(s.getDate());

        if (day == null) {
            day = new DayPlan(s.getDate());

            int spot = days.size();
            for (int i = 0; i < days.size(); i++) {
                if (s.getDate().isBefore(days.get(i).getDate())) {
                    spot = i;
                    break;
                }
            }
            days.add(spot, day);
        }

        day.add(s);
    }

    public ArrayList<DayPlan> getWeek(LocalDate monday) {
        ArrayList<DayPlan> week = new ArrayList<>();

        for (int i = 0; i < 7; i++) {
            LocalDate date = monday.plusDays(i);
            DayPlan day = getDay(date); 

            if (day == null) {
                day = new DayPlan(date); 
            }

            week.add(day);
        }

        return week; 
    }

    public void addCatchUp(Task task, String msg) {
        catchUp.add(task); 
        warnings.add(msg); 
    }

    public ArrayList<DayPlan> getDays() {
        return days;
    }

    public ArrayList<Task> getCatchUp() {
        return catchUp;
    }

    public ArrayList<String> getWarnings() {
        return warnings;
    }

    public String getSheetId() {
        return sheetId;
    }

    public LocalDateTime getBuiltAt() {
        return builtAt;
    }


}
