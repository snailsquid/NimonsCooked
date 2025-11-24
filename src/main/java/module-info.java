module com.ark.nimonscooked {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ark.nimonscooked to javafx.fxml;
    exports com.ark.nimonscooked;
}