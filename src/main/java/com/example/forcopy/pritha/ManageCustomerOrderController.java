package com.example.forcopy.pritha;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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

    private final ObservableList<ManageCustomerOrderProcessor> orderList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        orderStatusCB.getItems().addAll("Pending", "Confirmed", "Processing", "Completed", "Cancelled");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("total_amount"));
        orderDateTC.setCellValueFactory(new PropertyValueFactory<>("order_date"));
        tableView.setItems(orderList);
    }

    @FXML
    public void updateOrderOA(ActionEvent actionEvent) {
        var row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        row.setCustomer_name(customerNameTF.getText());
        row.setOrder_date(orderDateDP.getValue().toString());
        row.setOrder_status(orderStatusCB.getValue());
        tableView.refresh();
    }

    @FXML
    public void searchOrderOA(ActionEvent actionEvent) {
        String name = customerNameTF.getText().trim().toLowerCase();
        if (name.isEmpty()) return;
        tableView.setItems(orderList.filtered(
                r -> r.getCustomer_name().toLowerCase().contains(name)));
    }

    @FXML
    public void resetOA(ActionEvent actionEvent) {
        tableView.setItems(orderList);
        customerNameTF.clear();
        orderStatusCB.getSelectionModel().clearSelection();
        orderDateDP.setValue(null);
    }
}