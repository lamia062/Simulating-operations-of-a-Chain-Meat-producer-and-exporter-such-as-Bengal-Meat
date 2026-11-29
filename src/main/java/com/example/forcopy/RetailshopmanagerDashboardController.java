package com.example.forcopy;

import javafx.event.ActionEvent;
import javafx.scene.layout.BorderPane;

public class RetailshopmanagerDashboardController
{
    @javafx.fxml.FXML
    private BorderPane mainPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void processCustomerOrdersOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ProcessCustomerOrder.fxml", "Process Customer Order");
    }

    @javafx.fxml.FXML
    public void manageProductAvailabilityOA(ActionEvent actionEvent) {
        switchScene(actionEvent, "/com/example/forcopy/pritha/ManageProductAvailability.fxml", "Manage Product Availability");
    }

    @javafx.fxml.FXML
    public void monitorLowStockProductsOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/MonitorLowStock.fxml", "Monitor Low Stock");
    }

    @javafx.fxml.FXML
    public void viewCustomerFeedbackOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ViewCustomerFeedback.fxml", "View Customer Feedback");
    }

    @javafx.fxml.FXML
    public void manageRetailProductCatalogOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ManageRetailProductCatalog.fxml", "Manage Retail Product Catalog");
    }

    @javafx.fxml.FXML
    public void viewRetailInventoryOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/viewRetailnventory.fxml", "View Retail Inventory");
    }

    @javafx.fxml.FXML
    public void manageCustomerOrdersOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ManageCustomerOrder.fxml", "Manage Customer Orders");
    }

    @javafx.fxml.FXML
    public void generateDailySalesReportOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/GenerateDailySalesReport.fxml", "Generate Daily Sales Report");
    }
}