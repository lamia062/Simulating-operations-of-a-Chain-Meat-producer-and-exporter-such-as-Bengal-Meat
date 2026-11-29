package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageCustomerOrderController
{
    @javafx.fxml.FXML
    private TableColumn<ManageCustomerOrderProcessor, String> totalAmountTC;
    @javafx.fxml.FXML
    private DatePicker orderDateDP;
    @javafx.fxml.FXML
    private TableColumn<ManageCustomerOrderProcessor, String> orderDateTC;
    @javafx.fxml.FXML
    private ComboBox<String> orderStatusCB;
    @javafx.fxml.FXML
    private TableView<ManageCustomerOrderProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ManageCustomerOrderController, String> customerNameTC;
    @javafx.fxml.FXML
    private TextField customerNameTF;
    @javafx.fxml.FXML
    private TableColumn<ManageCustomerOrderProcessor, Integer> orderIdTC;

    @javafx.fxml.FXML
    public void initialize() {


        orderStatusCB.getItems().addAll("Pending", "Confirmed", "Processing", "Completed", "Cancelled");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("total_amount"));
        orderDateTC.setCellValueFactory(new PropertyValueFactory<>("order_date"));

    }

    @javafx.fxml.FXML
    public void updateOrderOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void resetOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOrderOA(ActionEvent actionEvent) {
    }
}