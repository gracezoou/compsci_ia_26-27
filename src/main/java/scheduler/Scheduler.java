package scheduler;

import java.time.LocalDate;
import java.util.ArrayList;

import scheduler.model.FreeBlock;
import scheduler.model.Plan; 
import scheduler.model.StudySession;
import scheduler.model.Task;

public class Scheduler {
    private LocalDate today; 
    private int MAX_STUDY = 45; 
    private int MIN_SESSION = 15; 

    public Scheduler() {
        today = LocalDate.now(); 
    }

    private void placeRegular(Task task, ArrayList<FreeBlock> blocks, Plan plan) {
        int part = 1; 

        for (FreeBlock block : blocks) {
            if (task.getRemaining() == 0) {
                break; 
            }

            if (block.getDate().isBefore(task.getDueDate()) && block.minutesLeft() > 0) {
                int minutes = Math.min(task.getRemaining(), block.minutesLeft());
                StudySession s = new StudySession(task, block.getDate(), block.nextStart(), minutes, part);
                
                plan.addSession(s); 

                task.reduce(minutes);
                block.use(minutes); 
                part = part + 1; 
            }
        }

        if (task.getRemaining() > 0) {
            plan.addCatchUp(task, "Not enough time to finish " + task.getName());
        }
    }
    
}
