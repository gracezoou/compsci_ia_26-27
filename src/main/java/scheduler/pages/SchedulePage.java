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

        Button btPrev = new Button("<");
        Button btNext = new Button(">");
        Label labelSynced = new Label("Last synced: Dec 15, 4:02 PM");

        Button btMon = new Button("Mon " + monday.getDayOfMonth() + " (min of work)");
        Button btTue = new Button("Tues " + monday.plusDays(1).getDayOfMonth() + " (min of work)");
        Button btWed = new Button("Wed " + monday.plusDays(2).getDayOfMonth() + " (min of work)");
        Button btThu = new Button("Thurs " + monday.plusDays(3).getDayOfMonth() + " (min of work)");
        Button btFri = new Button("Fri " + monday.plusDays(4).getDayOfMonth() + " (min of work)");
        Button btSat = new Button("Sat " + monday.plusDays(5).getDayOfMonth() + " (min of work)");
        Button btSun = new Button("Sun " + monday.plusDays(6).getDayOfMonth() + " (min of work)");
        Button btResync = new Button("Re-sync");

        Label dayTitle = new Label(shownDate.format(DateTimeFormatter.ofPattern("EEEE, MMM d")));
        Label catchUpTitle = new Label("Catch-up bin");
        Button btChangeSheet = new Button("Change Sheet");

        Label pageTitle = new Label("Week of " + monday.format(DateTimeFormatter.ofPattern("MMM d, yyyy")));
        pageTitle.setFont(MainApp.PAGE_HEADING_FONT);
        pageTitle.setPadding(new Insets(0,10,0,10));

        btMon.setOnAction(e -> showSchedulePage(stage, monday));
        btTue.setOnAction(e -> showSchedulePage(stage, monday.plusDays(1)));
        btWed.setOnAction(e -> showSchedulePage(stage, monday.plusDays(2)));
        btThu.setOnAction(e -> showSchedulePage(stage, monday.plusDays(3)));
        btFri.setOnAction(e -> showSchedulePage(stage, monday.plusDays(4)));
        btSat.setOnAction(e -> showSchedulePage(stage, monday.plusDays(5)));
        btSun.setOnAction(e -> showSchedulePage(stage, monday.plusDays(6)));

        btPrev.setOnAction(e -> showSchedulePage(stage, shownDate.minusWeeks(1)));
        btNext.setOnAction(e -> showSchedulePage(stage, shownDate.plusWeeks(1)));

        btResync.setOnAction(e -> labelSynced.setText("Last synced: just now"));
        btChangeSheet.setOnAction(e -> ConnectPage.showConnectPage(stage));

        HBox hboxWeek = new HBox(15);
        hboxWeek.setAlignment(Pos.CENTER_LEFT);
        hboxWeek.getChildren().addAll(btPrev, pageTitle, btNext, labelSynced);

        HBox hboxDays = new HBox(5);
        hboxDays.setAlignment(Pos.CENTER_LEFT);
        hboxDays.getChildren().addAll(btMon, btTue, btWed, btThu, btFri, btSat, btSun, btResync);

        VBox vb = new VBox(15);
        vb.setAlignment(Pos.TOP_LEFT);
        vb.setPadding(new Insets(20,40,20,40));
        vb.getChildren().addAll(hboxWeek, hboxDays, dayTitle, gp, catchUpTitle, btChangeSheet);

        Scene scene = new Scene(vb);

        stage.setScene(scene);
        stage.show();
    }
}
