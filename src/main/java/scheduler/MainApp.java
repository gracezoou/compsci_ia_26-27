package scheduler;

import java.io.FileInputStream;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Properties;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import scheduler.model.FreeBlock;
import scheduler.model.Plan;
import scheduler.model.Task;
import scheduler.pages.ConnectPage;
import scheduler.pages.SchedulePage;

public class MainApp extends Application {
    public static final Font PAGE_HEADING_FONT = new Font("vividly", 28);
    public static final Font TABLE_HEADING_FONT = new Font("vividly", 24);
    public static final Font TABLE_BODY_FONT = new Font("vividly", 22);

    private static SheetReader reader;
    private static Scheduler scheduler = new Scheduler();
    private static PlanFile planFile = new PlanFile();
    private static Plan plan;
    private static LocalDate weekStart;
    private static LocalDate shownDate;
    private static String sheetId;
    private static Stage stage;

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage) {
        stage = primaryStage;

        if (planFile.exists()) {
            try {
                plan = planFile.load();
                sheetId = plan.getSheetId();
                showPlan(LocalDate.now());
                return;
            } catch (Exception e) {
                System.out.println("Could not read plan.csv");
            }
        }
        showConnect();
    }

    public static void showConnect() {
        ConnectPage.showConnectPage(stage);
    }

    public static void showPlan(LocalDate date) {
        shownDate = date;
        weekStart = date.with(DayOfWeek.MONDAY);
        SchedulePage.showSchedulePage(stage, date);
    }

    public static void selectDay(LocalDate date) {
        showPlan(date);
    }

    public static void changeWeek(int step) {
        showPlan(shownDate.plusWeeks(step));
    }

    public static void connect(String link) throws Exception {
        readSheet(SheetReader.extractId(link));
        showPlan(LocalDate.now());
    }

    public static void resync() throws Exception {
        readSheet(sheetId);
        showPlan(shownDate);
    }

    private static void readSheet(String id) throws Exception {
        Properties props = new Properties();
        FileInputStream in = new FileInputStream("config.properties");
        props.load(in);
        in.close();

        reader = new SheetReader(props.getProperty("apiKey"), id);

        ArrayList<Task> tasks = reader.readAssignments();
        ArrayList<FreeBlock> blocks = reader.readFrees();

        Plan newPlan = scheduler.buildPlan(tasks, blocks);
        for (String error : reader.getRowErrors()) {
            newPlan.getWarnings().add(error);
        }
        planFile.save(newPlan, id);

        plan = newPlan;
        sheetId = id;
    }

    public static Plan getPlan() {
        return plan;
    }
}
