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
import scheduler.MainFrame;


public class ConnectPage {
    public static void showConnectPage (Stage stage) {       
        GridPane gp = new GridPane();
        gp.setAlignment(Pos.TOP_CENTER);
        gp.setHgap(20);
        gp.setVgap(10);

        Label labelLink = new Label("Google Sheet link");
        labelLink.setFont(MainFrame.TABLE_HEADING_FONT);
        gp.add(labelLink, 0, 0);

        TextField txtLink = new TextField();
        gp.add(txtLink, 1, 0);
        Label errorLabel = new Label("");

        Button btLoad = new Button("Load");
        btLoad.setOnAction(e -> {
                String link = txtLink.getText();
                if (link.contains("docs.google.com/spreadsheets/d/")) {
                } else {
                    errorLabel.setText("Error: that is not a Google Sheet link.");
                }
        });

        HBox hbox = new HBox();
        hbox.setPadding(new Insets(30,0,0,0));
        hbox.setAlignment(Pos.TOP_CENTER);
        hbox.getChildren().addAll(btLoad);

        Label pageTitle = new Label("Setup (first time only)");
        pageTitle.setFont(MainFrame.PAGE_HEADING_FONT);
        pageTitle.setPadding(new Insets(0,0,30,0));

        VBox vb = new VBox();
        vb.setAlignment(Pos.TOP_CENTER);
        vb.getChildren().addAll(pageTitle, gp, hbox, errorLabel);

        Scene scene = new Scene(vb);

        stage.setScene(scene);
        stage.show();
    }




}