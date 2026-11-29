package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageRetailProductCatalogController
{
    @javafx.fxml.FXML
    private TableColumn<ManageRetailProductCatalogProcessor, Double> priceTC;
    @javafx.fxml.FXML
    private TableColumn<ManageRetailProductCatalogProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField productNameTF;
    @javafx.fxml.FXML
    private TableView<ManageRetailProductCatalogProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ManageRetailProductCatalogProcessor, String> categoryTC;
    @javafx.fxml.FXML
    private TableColumn<ManageRetailProductCatalogProcessor, String> minimumStockTC;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<ManageRetailProductCatalogProcessor, Integer> productIdTC;

    @javafx.fxml.FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));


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