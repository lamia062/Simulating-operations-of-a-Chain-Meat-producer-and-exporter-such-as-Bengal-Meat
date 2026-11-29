package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class viewRetailnventoryController
{
    @javafx.fxml.FXML
    private TableColumn<viewRetailnventoryProcessor, String> productTC;
    @javafx.fxml.FXML
    private TableColumn<viewRetailnventoryProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TableView<viewRetailnventoryProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<viewRetailnventoryProcessor, String> categoryTC;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<viewRetailnventoryProcessor, Integer> productIdTC;
    @javafx.fxml.FXML
    private TableColumn<viewRetailnventoryProcessor, String> stockStatusTC;
    @javafx.fxml.FXML
    private ComboBox<String> stockStatusCB;


    @javafx.fxml.FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");
        stockStatusCB.getItems().addAll("Available", "Low Stock", "Out of Stock");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        stockStatusTC.setCellValueFactory(new PropertyValueFactory<>("stock_status"));

    }

    @javafx.fxml.FXML
    public void refreshOA(ActionEvent actionEvent) {

    }


    @javafx.fxml.FXML
    public void viewDetailsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }
}