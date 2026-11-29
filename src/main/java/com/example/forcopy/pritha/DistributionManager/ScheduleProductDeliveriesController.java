package com.example.forcopy.pritha.DistributionManager;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ScheduleProductDeliveriesController
{
    @javafx.fxml.FXML
    private TableColumn<ScheduleProductDeliveriesProcessor, String> deliveryStatusTC;
    @javafx.fxml.FXML
    private DatePicker deliveryDateDP;
    @javafx.fxml.FXML
    private TextField driverNameTF;
    @javafx.fxml.FXML
    private TableColumn<ScheduleProductDeliveriesProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField scheduleIdTF;
    @javafx.fxml.FXML
    private TextField productNameTF;
    @javafx.fxml.FXML
    private TableView<ScheduleProductDeliveriesProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ScheduleProductDeliveriesProcessor, String> customerNameTC;
    @javafx.fxml.FXML
    private TableColumn<ScheduleProductDeliveriesProcessor, Integer> orderIdTC;

    @javafx.fxml.FXML
    public void initialize() {

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        deliveryStatusTC.setCellValueFactory(new PropertyValueFactory<>("delivery_status"));
    }

    @javafx.fxml.FXML
    public void scheduleDeliveryOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateScheduleOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearOA(ActionEvent actionEvent) {
    }
}