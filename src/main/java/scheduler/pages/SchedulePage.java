package scheduler.pages;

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
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.TOP_CENTER);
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

        Button btMon = new Button("Mon 14 (min of work)");
        Button btTue = new Button("Tues 15 (min of work)");
        Button btWed = new Button("Wed 16 (min of work)");
        Button btThu = new Button("Thurs 17 (min of work)");
        Button btFri = new Button("Fri 18 (min of work)");
        Button btSat = new Button("Sat 19 (min of work)");
        Button btSun = new Button("Sun 20 (min of work)");
        Button btResync = new Button("Re-sync");

        Label dayTitle = new Label("Tuesday, Dec 15");
        Label catchUpTitle = new Label("Catch-up bin");
        Button btChangeSheet = new Button("Change Sheet");

        Label pageTitle = new Label("Week of Dec 14, 2026");
        pageTitle.setFont(MainApp.PAGE_HEADING_FONT);
        pageTitle.setPadding(new Insets(0,0,30,0));

        btMon.setOnAction(e -> dayTitle.setText("Monday, Dec 14"));
        btTue.setOnAction(e -> dayTitle.setText("Tuesday, Dec 15"));
        btWed.setOnAction(e -> dayTitle.setText("Wednesday, Dec 16"));
        btThu.setOnAction(e -> dayTitle.setText("Thursday, Dec 17"));
        btFri.setOnAction(e -> dayTitle.setText("Friday, Dec 18"));
        btSat.setOnAction(e -> dayTitle.setText("Saturday, Dec 19"));
        btSun.setOnAction(e -> dayTitle.setText("Sunday, Dec 20"));

        btPrev.setOnAction(e -> pageTitle.setText("Week of Dec 7, 2026"));
        btNext.setOnAction(e -> pageTitle.setText("Week of Dec 21, 2026"));

        btResync.setOnAction(e -> labelSynced.setText("Last synced: just now"));
        btChangeSheet.setOnAction(e -> ConnectPage.showConnectPage(stage));

        HBox hboxWeek = new HBox();
        hboxWeek.setAlignment(Pos.TOP_CENTER);
        hboxWeek.getChildren().addAll(btPrev, pageTitle, btNext, labelSynced);

        HBox hboxDays = new HBox();
        hboxDays.setAlignment(Pos.TOP_CENTER);
        hboxDays.getChildren().addAll(btMon, btTue, btWed, btThu, btFri, btSat, btSun, btResync);

        VBox vb = new VBox();
        vb.setAlignment(Pos.TOP_CENTER);
        vb.getChildren().addAll(hboxWeek, hboxDays, dayTitle, gp, catchUpTitle, btChangeSheet);

        Scene scene = new Scene(vb);

        stage.setScene(scene);
        stage.show();
    }
}
