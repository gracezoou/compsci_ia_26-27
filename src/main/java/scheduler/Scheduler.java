package scheduler;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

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

    public Plan buildPlan(ArrayList<Task> tasks, ArrayList<FreeBlock> blocks) {
        Plan plan = new Plan("", LocalDateTime.now());

        ArrayList<FreeBlock> sorted = new ArrayList<>();
        for (FreeBlock block : blocks) {
            if (block.getDate().isBefore(today)) {
                continue;
            }
            sorted.add(block);
        }
        Collections.sort(sorted);

        PriorityQueue<Task> queue = new PriorityQueue<>();
        for (Task task : tasks) {
            queue.add(task);
        }

        while (!queue.isEmpty()) {
            Task task = queue.poll();
            if (task.isAssessment()) {
                placeStudy(task, sorted, plan);
            } else {
                placeRegular(task, sorted, plan);
            }
        }

        return plan;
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

    private void placeStudy(Task task, ArrayList<FreeBlock> blocks, Plan plan) {
        LocalDate lastDay = task.getDueDate().minusDays(2);
        int part = 1;
        boolean placed = true;

        while (task.getRemaining() > 0 && placed) {
            placed = false;
            LocalDate usedDate = null;

            for (FreeBlock block : blocks) {
                if (task.getRemaining() == 0) {
                    break;
                }

                if (!block.getDate().isAfter(lastDay) && !block.getDate().equals(usedDate)
                        && block.minutesLeft() > 0) {
                    int minutes = Math.min(MAX_STUDY, Math.min(task.getRemaining(), block.minutesLeft()));
                    StudySession s = new StudySession(task, block.getDate(), block.nextStart(), minutes, part);
                    plan.addSession(s);

                    task.reduce(minutes);
                    block.use(minutes);
                    part = part + 1;
                    usedDate = block.getDate();
                    placed = true;
                }
            }
        }

        if (task.getRemaining() > 0) {
            plan.addCatchUp(task, "Not enough free time to study for " + task.getName() + " before " + task.getDueDate());
        }
    }
}
