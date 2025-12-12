module com.ark.nimonscooked {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.compiler;
    requires javafx.graphics;
    requires java.management;


    opens com.ark.nimonscooked to javafx.fxml;
    exports com.ark.nimonscooked;
}