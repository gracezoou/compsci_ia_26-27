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

    public void add(StudySession s) {
        for (int i = 0; i < sessions.size(); i++) {
                if (s.getStart().isBefore(sessions.get(i).getStart())) {
                    sessions.add(i, s);
                    return;
                }
        }
        sessions.add(s);
    }

    public ArrayList<StudySession> getSessions() {
        return sessions;
    }

    public int totalMinutes() {
        int total = 0;
        for (StudySession s : sessions) {
            total = total + s.getMinutes();
        }
        return total; 
    }

    public LocalDate getDate() {
        return date; 
    }

}
