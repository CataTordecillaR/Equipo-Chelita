module com.chelitas.chelitasrecord {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.chelitas.chelitasrecord to javafx.fxml;
    opens com.chelitas.chelitasrecord.controlador to javafx.fxml;
    opens com.chelitas.chelitasrecord.modelo to javafx.fxml;

    exports com.chelitas.chelitasrecord;
}