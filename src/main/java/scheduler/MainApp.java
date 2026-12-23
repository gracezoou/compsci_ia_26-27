package scheduler;

import java.time.LocalDate;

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
import scheduler.model.Plan;
import scheduler.pages.ConnectPage;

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

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage)  {
       ConnectPage.showConnectPage(primaryStage);
}

    public static void showConnect() {
    }

    public static void showPlan(LocalDate date) {
    }

    public static void selectDay(LocalDate date) {
    }

    public static void changeWeek(int step) {
    }

    public static void resync() {
    }
}
