package application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

import db.DBUtil;

public class AddSupplierView {

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Add Supplier");

        // Layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);

        // Controls

        Label nameLabel = new Label("Supplier Name:");
        TextField nameField = new TextField();


        Button addBtn = new Button("Add Supplier");

        // Add nodes to layout
        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 1, 1);

        
        grid.add(addBtn, 1, 4);

        // Button action
        addBtn.setOnAction(e -> {
            addSupplier(
                    nameField.getText()
            );
        });

        stage.setScene(new Scene(grid, 350, 250));
        stage.show();
    }

    // Method to insert supplier into database
    private void addSupplier(String name) {
        String sql = "INSERT INTO Suppliers (SName) VALUES (?)";

        try (Connection conn = DBUtil.getConnection();// هذه تعمل تسكير للاتصال لوحدها
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            
            ps.executeUpdate();
            System.out.println("Supplier added successfully!");

        } catch (Exception ex) {
            ex.printStackTrace();
            
        }
    }
}
