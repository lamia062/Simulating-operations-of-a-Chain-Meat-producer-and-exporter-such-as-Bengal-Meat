package com.example.forcopy.pritha;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class GenerateDailySalesReportController
{
    @javafx.fxml.FXML
    private TableColumn<GenerateDailySalesReportProcessor, String> totalAmountTC;
    @javafx.fxml.FXML
    private TableColumn<GenerateDailySalesReportProcessor, LocalDate> saleDateTC;
    @javafx.fxml.FXML
    private ComboBox<String>paymentMethodCB;
    @javafx.fxml.FXML
    private TableColumn<GenerateDailySalesReportProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField totalSalesTF;
    @javafx.fxml.FXML
    private TableView<GenerateDailySalesReportProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<GenerateDailySalesReportProcessor, Integer> orderIdTC;
    @javafx.fxml.FXML
    private TextField totalOrderTC;
    @javafx.fxml.FXML
    private DatePicker reportDateDP;


    private final ObservableList<GenerateDailySalesReportProcessor> reportList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        paymentMethodCB.getItems().addAll("Cash", "Card", "Bkash", "Nagad");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        saleDateTC.setCellValueFactory(new PropertyValueFactory<>("sale_date"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("total_amount"));
        tableView.setItems(reportList);
    }

    @FXML
    public void generateReportOA(ActionEvent actionEvent) {
        if (reportDateDP.getValue() == null || paymentMethodCB.getValue() == null) return;
        reportList.add(new GenerateDailySalesReportProcessor(
                reportDateDP.getValue().toString(),
                Integer.parseInt(totalOrderTC.getText().trim()),
                Double.parseDouble(totalSalesTF.getText().trim()),
                paymentMethodCB.getValue(),
                0.0, "", "", reportDateDP.getValue()));
    }

    @FXML
    public void exportReportOA(ActionEvent actionEvent) {
        var row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        new Alert(Alert.AlertType.INFORMATION, "Date: " + row.getReport_date()
                + "\nOrders: " + row.getTotal_orders()
                + "\nSales: " + row.getTotal_sales()
                + "\nPayment: " + row.getPayment_method()).showAndWait();
    }
}