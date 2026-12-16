package scheduler.pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.util.Properties;
import scheduler.SheetReader;
import scheduler.MainApp;


public class ConnectPage {
    public static void showConnectPage (Stage stage) {       
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.TOP_LEFT);
        gp.setHgap(20);
        gp.setVgap(10);

        Label labelLink = new Label("Google Sheet link");
        labelLink.setFont(MainApp.TABLE_HEADING_FONT);
        gp.add(labelLink, 0, 0);

        TextField txtLink = new TextField();
        gp.add(txtLink, 1, 0);
        Label errorLabel = new Label("");

        Button btLoad = new Button("Load");
        btLoad.setOnAction(e -> {
                String link = txtLink.getText();
                if (link.contains("docs.google.com/spreadsheets/d/")) {
                    errorLabel.setText("");
                    try {
                        Properties props = new Properties();
                        props.load(new FileInputStream("config.properties"));
                        String apiKey = props.getProperty("apiKey");

                        SheetReader reader = new SheetReader(apiKey);
                        reader.extractId(link);
                        reader.readTab("Assignments!A2:E");
                        reader.readTab("Frees!A2:C");

                        SchedulePage.showSchedulePage(stage);
                    } catch (Exception ex) {
                        errorLabel.setText("Error: Could not load that sheet. Make sure it is shared with \"Anyone with the link\" and has Assignments and Frees tabs.");
                    }
                } else {
                    errorLabel.setText("Error: That link is not a Google Sheet. Check the link and try again.");
                }
        });

        HBox hbox = new HBox();
        hbox.setPadding(new Insets(10,0,0,0));
        hbox.setAlignment(Pos.TOP_LEFT);
        hbox.getChildren().addAll(btLoad);

        Label pageTitle = new Label("Setup (first time only)");
        pageTitle.setFont(MainApp.PAGE_HEADING_FONT);
        pageTitle.setPadding(new Insets(0,0,10,0));

        Label step1 = new Label("1. Make a Google Sheet with two tabs: \"Assignments\" with columns (Name, Class, Type, Due Date,\nand Est. Minutes) and \"Frees\" with columns (Date, Start, and End). Enter free time only up to your\nbedtime");
        Label step2 = new Label("2. Click Share → General access → \"Anyone with the link\" → viewer");
        Label step3 = new Label("3. Copy the link and paste it below");

        VBox vb = new VBox(15);
        vb.setAlignment(Pos.TOP_LEFT);
        vb.setPadding(new Insets(30,50,30,50));
        vb.getChildren().addAll(pageTitle, step1, step2, step3, gp, hbox, errorLabel);

        Scene scene = new Scene(vb);

        stage.setScene(scene);
        stage.show();
    }




}