package com.example.forcopy.pritha.DistributionManager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class TrackDeliveryStatusController
{
    @javafx.fxml.FXML
    private TextField deliveryIdTF;
    @javafx.fxml.FXML
    private TableColumn<TrackDeliveryStatusProcessor, String> deliveryStatusTC;
    @javafx.fxml.FXML
    private ComboBox<String> deliveryStatusCB;
    @javafx.fxml.FXML
    private DatePicker deliveryDateDP;
    @javafx.fxml.FXML
    private TableColumn<TrackDeliveryStatusController, String> driverNameTC;
    @javafx.fxml.FXML
    private TableColumn<TrackDeliveryStatusProcessor, String> vehicleNumberTC;
    @javafx.fxml.FXML
    private TableView<TrackDeliveryStatusProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<TrackDeliveryStatusProcessor, Integer> orderIdTC;
    @javafx.fxml.FXML
    private TableColumn<TrackDeliveryStatusProcessor, String> deliveryDateTC;

    @javafx.fxml.FXML
    public void initialize() {

        deliveryStatusCB.getItems().addAll("Pending", "Processing", "Shipped", "In Transit", "Delivered", "Failed");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        deliveryDateTC.setCellValueFactory(new PropertyValueFactory<>("delivery_date"));
        driverNameTC.setCellValueFactory(new PropertyValueFactory<>("driver_name"));
        vehicleNumberTC.setCellValueFactory(new PropertyValueFactory<>("vehicle_number"));
        deliveryStatusTC.setCellValueFactory(new PropertyValueFactory<>("delivery_status"));
    }

    @javafx.fxml.FXML
    public void refreshOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void truckStatusOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }
}