package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.utils.SceneSwitcher;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class ProductionManagerDashboardController
{
    @javafx.fxml.FXML
    private Label activeBatchesLabel;
    @javafx.fxml.FXML
    private Label totalProductionLabel;
    @javafx.fxml.FXML
    private Label completedBatchesLabel;
    @javafx.fxml.FXML
    private Label productionManagerDashboardLabel;

    @javafx.fxml.FXML
    public void initialize() {
        activeBatchesLabel.setText("12");
        totalProductionLabel.setText("5,400 kg");
        completedBatchesLabel.setText("45");
        productionManagerDashboardLabel.setText("Welcome,Production Manager");
    }

    @javafx.fxml.FXML
    public void productionProgressButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionProgress.fxml", "Production Progress");
    }

    @javafx.fxml.FXML
    public void productionCostButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionCost.fxml", "Production Capacity");
    }

    @javafx.fxml.FXML
    public void productionCapacityButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionCapacity.fxml", "Production Schedule");
    }

    @javafx.fxml.FXML
    public void productionScheduleButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionSchedule.fxml", "Production Schedule");
    }

    @javafx.fxml.FXML
    public void productionTaskButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionTask.fxml", "Production Task");
    }

    @javafx.fxml.FXML
    public void logoutButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/Login.fxml", "Login");

    }

    @javafx.fxml.FXML
    public void productionReportButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionReport.fxml", "Production Report");

    }

    @javafx.fxml.FXML
    public void rawMaterialButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/RawMaterial.fxml", "RawMaterial");
    }

    @javafx.fxml.FXML
    public void productionBatchButton(ActionEvent actionEvent) {
        SceneSwitcher.switchScene(actionEvent, "/com/example/forcopy/Sayma_2432033/ProductionManager/ProductionBatch.fxml", "Production Batch");

    }
}