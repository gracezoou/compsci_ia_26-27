package scheduler;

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
import scheduler.pages.ConnectPage;

public class MainFrame extends Application {
    public static final Font PAGE_HEADING_FONT = new Font("vividly", 28);
    public static final Font TABLE_HEADING_FONT = new Font("vividly", 24);
    public static final Font TABLE_BODY_FONT = new Font("vividly", 22);

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage)  {
       ConnectPage.showConnectPage(primaryStage);
}
    




}