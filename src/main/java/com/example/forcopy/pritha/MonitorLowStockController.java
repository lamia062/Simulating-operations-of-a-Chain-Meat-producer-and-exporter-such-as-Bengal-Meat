package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MonitorLowStockController
{
    @javafx.fxml.FXML
    private TextField priceTC;
    @javafx.fxml.FXML
    private TableColumn<MonitorLowStockProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField productNameTF;
    @javafx.fxml.FXML
    private TableView<MonitorLowStockProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<MonitorLowStockProcessor, String> categoryTC;
    @javafx.fxml.FXML
    private TableColumn<MonitorLowStockProcessor, String> minimumStockTC;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<MonitorLowStockProcessor, Integer> productIdTC;

    @javafx.fxml.FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        minimumStockTC.setCellValueFactory(new PropertyValueFactory<>("minimum_stock"));

    }

    @javafx.fxml.FXML
    public void refreshOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void checkStockOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }
}