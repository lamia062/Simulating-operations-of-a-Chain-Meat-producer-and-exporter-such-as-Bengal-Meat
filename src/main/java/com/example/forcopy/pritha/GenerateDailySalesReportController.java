package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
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

    @javafx.fxml.FXML
    public void initialize() {

        paymentMethodCB.getItems().addAll("Cash", "Card", "Bkash", "Nagad");

        orderIdTC.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        saleDateTC.setCellValueFactory(new PropertyValueFactory<>("sale_date"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        totalAmountTC.setCellValueFactory(new PropertyValueFactory<>("total_amount"));

    }

    @javafx.fxml.FXML
    public void exportReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generateReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearOA(ActionEvent actionEvent) {
    }
}