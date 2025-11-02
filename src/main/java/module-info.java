module com.playko.mathhero {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.playko.mathhero to javafx.fxml;
    exports com.playko.mathhero;
}
