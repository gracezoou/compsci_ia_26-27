package scheduler;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

import scheduler.model.DayPlan;
import scheduler.model.Plan;
import scheduler.model.StudySession;
import scheduler.model.Task;
import scheduler.model.TaskType;

public class PlanFile {

    private String path = "plan.csv";

    public boolean exists() {
        File file = new File(path);
        return file.exists();
    }

    public void save(Plan plan, String sheetId) throws Exception {
        PrintWriter out = new PrintWriter(new FileWriter(path));

        out.println(sheetId + "," + plan.getBuiltAt());

        for (DayPlan day : plan.getDays()) {
            for (StudySession s : day.getSessions()) {
                out.println(s.toCsvRow());
            }
        }

        for (String msg : plan.getWarnings()) {
            out.println("CATCHUP," + msg);
        }

        out.close();
    }

    public Plan load() throws Exception {
        Scanner in = new Scanner(new File(path));

        String[] first = in.nextLine().split(",");
        Plan plan = new Plan(first[0], LocalDateTime.parse(first[1]));

        while (in.hasNextLine()) {
            String[] parts = in.nextLine().split(",");
 
            if (parts[0].equals("CATCHUP")) {
                plan.getWarnings().add(parts[1]);
            } else {
                LocalDate date = LocalDate.parse(parts[0]);
                LocalTime start = LocalTime.parse(parts[1]);
                String name = parts[3];
                String course = parts[4];
                TaskType type = TaskType.valueOf(parts[5]);
                LocalDate dueDate = LocalDate.parse(parts[6]);
                int minutes = Integer.parseInt(parts[7]);

                Task task = new Task(name, course, type, dueDate, minutes);
                StudySession s = new StudySession(task, date, start, minutes, 1);
                plan.addSession(s);
            }
        }

        in.close();
        return plan;
    }
}
