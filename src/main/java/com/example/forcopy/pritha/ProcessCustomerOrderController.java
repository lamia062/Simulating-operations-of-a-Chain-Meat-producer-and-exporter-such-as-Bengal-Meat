package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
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

    @javafx.fxml.FXML
    public void initialize() {

        orderStatusCB.getItems().addAll("Pending", "Confirmed", "Processing", "Completed", "Cancelled");
        paymentStatusCB.getItems().addAll("Paid", "Unpaid", "Pending", "Failed");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        orderDateTC.setCellValueFactory(new PropertyValueFactory<>("order_date"));
        paymentStatusTC.setCellValueFactory(new PropertyValueFactory<>("payment_status"));

    }

    @javafx.fxml.FXML
    public void confirmOrderOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void cancelOrderOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }
}