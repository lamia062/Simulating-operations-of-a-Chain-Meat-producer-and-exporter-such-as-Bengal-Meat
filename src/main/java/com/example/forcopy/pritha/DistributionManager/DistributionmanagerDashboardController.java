package com.example.forcopy.pritha.DistributionManager;

import com.example.utils.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.layout.BorderPane;

public class DistributionmanagerDashboardController
{
    @javafx.fxml.FXML
    private BorderPane mainPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void viewCustomerFeedbackOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ViewCustomerFeedback.fxml", "View Customer Feedback");
    }

    @javafx.fxml.FXML
    public void scheduleProductDeliveriesOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ScheduleProductDeliveries.fxml", "Schedule Product Deliveries");
    }

    @javafx.fxml.FXML
    public void allocateStockforDistributionOA(ActionEvent actionEvent){
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/AllocateStockforDistribution.fxml", "Allocate Stock for Distribution");
    }

    @javafx.fxml.FXML
    public void viewRetailInventoryOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/viewconfirmedRetailandExportStockRequests.fxml", "View Confirmed Retail and Export Stock Requests");
    }

    @javafx.fxml.FXML
    public void manageDeliveryIssuesOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/ManageDeliveryIssues.fxml", "Manage Delivery Issues");
    }

    @javafx.fxml.FXML
    public void checkStockAvailabilityOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/CheckStockAvailabilitys.fxml", "Check Stock Availability");
    }

    @javafx.fxml.FXML
    public void assignDistributionVehiclesOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/AssignDistributionVehicles.fxml", "Assign Distribution Vehicles");
    }

    @javafx.fxml.FXML
    public void generateDistributionReportsOA(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/pritha/GenerateDistributionReports.fxml", "Generate Distribution Reports");
    }
    }
}