module com.chelitas.chelitasrecord {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.chelitas.chelitasrecord to javafx.fxml;
    exports com.chelitas.chelitasrecord;
}