package com.example.forcopy.pritha;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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

    private final ObservableList<MonitorLowStockProcessor> stockList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        minimumStockTC.setCellValueFactory(new PropertyValueFactory<>("minimum_stock"));
        tableView.setItems(stockList);
    }

    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String name = productNameTF.getText().trim().toLowerCase();
        String category = categoryCB.getValue();
        tableView.setItems(stockList.filtered(r ->
                (name.isEmpty() || r.getProduct_name().toLowerCase().contains(name))
                        && (category == null || r.getCategory().equals(category))));
    }

    @FXML
    public void checkStockOA(ActionEvent actionEvent) {
        MonitorLowStockProcessor row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Stock Check");
        alert.setHeaderText("Product #" + row.getProduct_id());
        alert.setContentText("Name: " + row.getProduct_name()
                + "\nCategory: " + row.getCategory()
                + "\nMinimum Stock: " + row.getMinimum_stock());
        alert.showAndWait();
    }

    @FXML
    public void refreshOA(ActionEvent actionEvent) {
        tableView.setItems(stockList);
        productNameTF.clear();
        priceTC.clear();
        categoryCB.getSelectionModel().clearSelection();
    }
}
