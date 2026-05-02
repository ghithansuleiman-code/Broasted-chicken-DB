// ui/TableUtilsFX.java
package utils;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class TableUtilsFX {

    public static void populateTable(ResultSet rs,
                                     TableView<ObservableList<Object>> table) throws SQLException {

        table.getItems().clear();
        table.getColumns().clear();

        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        // Create columns dynamically
        for (int col = 0; col < columnCount; col++) {
            final int colIndex = col;
            String colName = meta.getColumnLabel(col + 1);

            TableColumn<ObservableList<Object>, Object> column =
                    new TableColumn<>(colName);

            column.setCellValueFactory(cellData ->
                    new ReadOnlyObjectWrapper<>(cellData.getValue().get(colIndex)));

            table.getColumns().add(column);
        }

        // Add data
        while (rs.next()) {
            ObservableList<Object> row = FXCollections.observableArrayList();
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            table.getItems().add(row);
        }
    }
}
