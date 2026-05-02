// MainApp.java
package application;

import java.sql.SQLException;
import java.sql.Statement;

import db.DBUtil;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
    		new AddSupplierView().show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
