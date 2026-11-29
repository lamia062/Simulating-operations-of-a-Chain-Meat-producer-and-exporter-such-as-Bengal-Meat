package com.example.forcopy.pritha;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProcessCustomerOrderController
{
    @javafx.fxml.FXML
    private TableColumn<ProcessCustomerOrderProcessor, String> orderDateTC;
    @javafx.fxml.FXML
    private ComboBox<String> orderStatusCB;
    @javafx.fxml.FXML
    private TextField orderIdTF;
    @javafx.fxml.FXML
    private TableView<ProcessCustomerOrderProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ProcessCustomerOrderProcessor, String> customerNameTC;
    @javafx.fxml.FXML
    private TableColumn<ProcessCustomerOrderProcessor, Integer> orderIdTC;
    @javafx.fxml.FXML
    private TableColumn<ProcessCustomerOrderProcessor, String> customerTC;
    @javafx.fxml.FXML
    private TableColumn<MonitorLowStockProcessor, String> paymentStatusTC;
    @javafx.fxml.FXML
    private ComboBox<String> paymentStatusCB;

    private final ObservableList<ProcessCustomerOrderProcessor> orderList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        orderStatusCB.getItems().addAll("Pending", "Confirmed", "Processing", "Completed", "Cancelled");
        paymentStatusCB.getItems().addAll("Paid", "Unpaid", "Pending", "Failed");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        orderDateTC.setCellValueFactory(new PropertyValueFactory<>("order_date"));
        paymentStatusTC.setCellValueFactory(new PropertyValueFactory<>("payment_status"));
        tableView.setItems(orderList);
    }

    @FXML
    public void confirmOrderOA(ActionEvent actionEvent) {
        ProcessCustomerOrderProcessor row = tableView.getSelectionModel().getSelectedItem();
        if (row == null || orderStatusCB.getValue() == null) return;
        row.setOrder_status(orderStatusCB.getValue());
        if (paymentStatusCB.getValue() != null) row.setPayment_status(paymentStatusCB.getValue());
        tableView.refresh();
    }

    @FXML
    public void cancelOrderOA(ActionEvent actionEvent) {
        ProcessCustomerOrderProcessor row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        row.setOrder_status("Cancelled");
        tableView.refresh();
    }

    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String id = orderIdTF.getText().trim();
        if (id.isEmpty()) return;
        tableView.setItems(orderList.filtered(
                r -> String.valueOf(r.getOrder_id()).equals(id)));
    }
}