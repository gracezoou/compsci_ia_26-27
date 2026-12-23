package scheduler.pages;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import scheduler.MainApp;
import scheduler.model.DayPlan;
import scheduler.model.StudySession;
import java.time.LocalDateTime;
import java.util.ArrayList;


public class SchedulePage {
    public static void showSchedulePage (Stage stage) {
        showSchedulePage(stage, LocalDate.now());
    }

    public static void showSchedulePage (Stage stage, LocalDate shownDate) {       
        LocalDate monday = shownDate.with(DayOfWeek.MONDAY);
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.TOP_LEFT);
        gp.setHgap(20);
        gp.setVgap(10);

        gp.add(new Label("Time"), 0, 0);
        gp.add(new Label("Task"), 1, 0);
        gp.add(new Label("Due"), 2, 0);
        gp.add(new Label("Class"), 3, 0);
        gp.add(new Label("Mins"), 4, 0);

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("h:mm");
        DateTimeFormatter dueFormat = DateTimeFormatter.ofPattern("MMM d");
        DayPlan day = MainApp.getPlan().getDay(shownDate);
        if (day != null) {
            int row = 1;
            for (StudySession s : day.getSessions()) {
                String name = s.getTask().getName();
                if (s.getTask().isAssessment()) {
                    name = "Study: " + name + " (part " + s.getPart() + ")";
                } else if (s.getPart() > 1) {
                    name = name + " (part " + s.getPart() + ")";
                }

                gp.add(new Label(s.getStart().format(timeFormat) + "-" + s.getEnd().format(timeFormat)), 0, row);
                gp.add(new Label(name), 1, row);
                gp.add(new Label(s.getTask().getDueDate().format(dueFormat)), 2, row);
                gp.add(new Label(s.getTask().getCourse()), 3, row);
                gp.add(new Label("" + s.getMinutes()), 4, row);
                row = row + 1;
            }
        }

        Button btPrev = new Button("<");
        Button btNext = new Button(">");
        LocalDateTime builtAt = MainApp.getPlan().getBuiltAt();
        Label labelSynced = new Label("Last synced: " + builtAt.format(DateTimeFormatter.ofPattern("MMM d, h:mm a")));
        ArrayList<DayPlan> week = MainApp.getPlan().getWeek(monday);

        Button btMon = new Button("Mon " + monday.getDayOfMonth() + " (" + week.get(0).totalMinutes() + " min)");
        Button btTue = new Button("Tues " + monday.plusDays(1).getDayOfMonth() + " (" + week.get(1).totalMinutes() + " min)");
        Button btWed = new Button("Wed " + monday.plusDays(2).getDayOfMonth() + " (" + week.get(2).totalMinutes() + " min)");
        Button btThu = new Button("Thurs " + monday.plusDays(3).getDayOfMonth() + " (" + week.get(3).totalMinutes() + " min)");
        Button btFri = new Button("Fri " + monday.plusDays(4).getDayOfMonth() + " (" + week.get(4).totalMinutes() + " min)");
        Button btSat = new Button("Sat " + monday.plusDays(5).getDayOfMonth() + " (" + week.get(5).totalMinutes() + " min)");
        Button btSun = new Button("Sun " + monday.plusDays(6).getDayOfMonth() + " (" + week.get(6).totalMinutes() + " min)");
        Button btResync = new Button("Re-sync");

        Label dayTitle = new Label(shownDate.format(DateTimeFormatter.ofPattern("EEEE, MMM d")));
        Label catchUpTitle = new Label("Catch-up bin");
        Button btChangeSheet = new Button("Change Sheet");

        Label pageTitle = new Label("Week of " + monday.format(DateTimeFormatter.ofPattern("MMM d, yyyy")));
        pageTitle.setFont(MainApp.PAGE_HEADING_FONT);
        pageTitle.setPadding(new Insets(0,10,0,10));

        btMon.setOnAction(e -> MainApp.selectDay(monday));
        btTue.setOnAction(e -> MainApp.selectDay(monday.plusDays(1)));
        btWed.setOnAction(e -> MainApp.selectDay(monday.plusDays(2)));
        btThu.setOnAction(e -> MainApp.selectDay(monday.plusDays(3)));
        btFri.setOnAction(e -> MainApp.selectDay(monday.plusDays(4)));
        btSat.setOnAction(e -> MainApp.selectDay(monday.plusDays(5)));
        btSun.setOnAction(e -> MainApp.selectDay(monday.plusDays(6)));

        btPrev.setOnAction(e -> MainApp.changeWeek(-1));
        btNext.setOnAction(e -> MainApp.changeWeek(1));

        btResync.setOnAction(e -> {
            try {
                MainApp.resync();
            } catch (Exception ex) {
                labelSynced.setText("Error: Could not re-sync. Check your internet and sheet.");
            }
        });
        btChangeSheet.setOnAction(e -> MainApp.showConnect());

        HBox hboxWeek = new HBox(15);
        hboxWeek.setAlignment(Pos.CENTER_LEFT);
        hboxWeek.getChildren().addAll(btPrev, pageTitle, btNext, labelSynced);

        HBox hboxDays = new HBox(5);
        hboxDays.setAlignment(Pos.CENTER_LEFT);
        hboxDays.getChildren().addAll(btMon, btTue, btWed, btThu, btFri, btSat, btSun, btResync);

        VBox vb = new VBox(15);
        vb.setAlignment(Pos.TOP_LEFT);
        vb.setPadding(new Insets(20,40,20,40));
        vb.getChildren().addAll(hboxWeek, hboxDays, dayTitle, gp, catchUpTitle);
        for (String warning : MainApp.getPlan().getWarnings()) {
            vb.getChildren().add(new Label(warning));
        }
        vb.getChildren().add(btChangeSheet);

        Scene scene = new Scene(vb);

        stage.setScene(scene);
        stage.show();
    }
}
