package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CheckStockAvailabilitysController
{
    @javafx.fxml.FXML
    private TableColumn<CheckStockAvailabilitysProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField productNameTF;
    @javafx.fxml.FXML
    private TableView<CheckStockAvailabilitysProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<CheckStockAvailabilitysProcessor, String> categoryTC;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<CheckStockAvailabilitysProcessor, Integer> productIdTC;
    @javafx.fxml.FXML
    private TableColumn<CheckStockAvailabilitysProcessor, Integer> requiredQuantityTC;
    @javafx.fxml.FXML
    private TextField productIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> stockStatusCB;

    private final ObservableList<CheckStockAvailabilitysProcessor> stockList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");
        stockStatusCB.getItems().addAll("Available", "Low Stock", "Out of Stock");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        requiredQuantityTC.setCellValueFactory(new PropertyValueFactory<>("required_quantity"));
        tableView.setItems(stockList);
    }

    @FXML
    public void searchOA(ActionEvent e) {
        String id = productIdTF.getText().trim();
        if (id.isEmpty()) return;
        tableView.setItems(stockList.filtered(
                r -> String.valueOf(r.getProduct_id()).equals(id)));
    }

    @FXML
    public void refreshOA(ActionEvent e) {
        tableView.setItems(stockList);
        productIdTF.clear();
        productNameTF.clear();
        categoryCB.getSelectionModel().clearSelection();
        stockStatusCB.getSelectionModel().clearSelection();
    }
}
