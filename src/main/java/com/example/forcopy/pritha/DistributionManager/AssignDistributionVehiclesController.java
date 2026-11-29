package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class AssignDistributionVehiclesController

{
    @javafx.fxml.FXML
    private TextField AssignmentIdTF;
    @javafx.fxml.FXML
    private TableColumn<AssignDistributionVehiclesProcessor, Integer> assignmentIdTC;
    @javafx.fxml.FXML
    private TableColumn<AssignDistributionVehiclesProcessor, String>vehicleNumberTC;
    @javafx.fxml.FXML
    private TableColumn<AssignDistributionVehiclesProcessor, String> driverNameTC;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleNumberCB;
    @javafx.fxml.FXML
    private TableColumn<AssignDistributionVehiclesProcessor, String> vehicleTypeTC;
    @javafx.fxml.FXML
    private ComboBox<String> vehicleStatusCB;
    @javafx.fxml.FXML
    private TableView<AssignDistributionVehiclesProcessor> tableView;

    private final ObservableList<AssignDistributionVehiclesProcessor> assignmentList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        vehicleNumberCB.getItems().addAll("Truck-01", "Truck-02", "Van-01", "Van-02");
        vehicleStatusCB.getItems().addAll("Available", "Assigned", "Under Maintenance");

        assignmentIdTC.setCellValueFactory(new PropertyValueFactory<>("assignment_id"));
        vehicleNumberTC.setCellValueFactory(new PropertyValueFactory<>("vehicle_number"));
        vehicleTypeTC.setCellValueFactory(new PropertyValueFactory<>("vehicle_type"));
        driverNameTC.setCellValueFactory(new PropertyValueFactory<>("driver_name"));
        tableView.setItems(assignmentList);
    }

    @FXML
    public void assignVehicleOA(ActionEvent e) {
        String v = vehicleNumberCB.getValue();
        String s = vehicleStatusCB.getValue();
        if (v == null || s == null) return;
        assignmentList.add(new AssignDistributionVehiclesProcessor(
                assignmentList.size() + 1, v, getType(v), getDriver(v), s));
    }

    @FXML
    public void updateAssignmentOA(ActionEvent e) {
        var r = tableView.getSelectionModel().getSelectedItem();
        if (r == null) return;
        r.setVehicle_number(vehicleNumberCB.getValue());
        r.setVehicle_status(vehicleStatusCB.getValue());
        tableView.refresh();
    }

    @FXML
    public void searchOA(ActionEvent e) {
        String idText = AssignmentIdTF.getText().trim();
        if (idText.isEmpty()) return;
        tableView.setItems(assignmentList.filtered(
                r -> String.valueOf(r.getAssignment_id()).equals(idText)));
    }

    private String getType(String v) {
        return v.startsWith("Truck") ? "Truck" : "Van";
    }

    private String getDriver(String v) {
        return switch (v) {
            case "Truck-01" -> "Rahim"; case "Truck-02" -> "Karim";
            case "Van-01" -> "Salam"; default -> "Jamal";
        };
    }
}