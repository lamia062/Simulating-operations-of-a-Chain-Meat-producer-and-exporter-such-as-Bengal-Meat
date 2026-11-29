module com.example.forcopy {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.forcopy to javafx.fxml;
    exports com.example.forcopy;
    exports com.example.forcopy.pritha.DistributionManager;
    opens com.example.forcopy.pritha.DistributionManager to javafx.fxml;
    exports com.example.forcopy.pritha.RetailShopManager;
    opens com.example.forcopy.pritha.RetailShopManager to javafx.fxml;
}