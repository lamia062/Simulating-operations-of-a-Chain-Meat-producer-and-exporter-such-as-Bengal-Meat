module com.example.forcopy {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;


    opens com.example.forcopy to javafx.fxml;
    exports com.example.forcopy;
    exports com.example.forcopy.ProductionManager;
    opens com.example.forcopy.ProductionManager to javafx.fxml;
}