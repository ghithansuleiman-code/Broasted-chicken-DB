module ProBaseWithPro {
	requires javafx.controls;
	requires java.sql;
    requires mysql.connector.j;
	requires javafx.graphics;
	
	opens application to javafx.graphics, javafx.fxml;
}
