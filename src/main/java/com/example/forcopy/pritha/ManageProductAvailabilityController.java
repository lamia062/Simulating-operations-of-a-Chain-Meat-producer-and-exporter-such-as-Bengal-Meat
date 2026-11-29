package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ManageProductAvailabilityController
{
    @javafx.fxml.FXML
    private TableColumn<ManageProductAvailabilityProcessor, String> productNameTC;
    @javafx.fxml.FXML
    private TextField productNameTF;
    @javafx.fxml.FXML
    private TableView<ManageProductAvailabilityProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ManageProductAvailabilityProcessor, String> UpdatedTC;
    @javafx.fxml.FXML
    private TextField lastUpdatedTC;
    @javafx.fxml.FXML
    private TableColumn<ManageProductAvailabilityProcessor, String> categoryTC;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<ManageProductAvailabilityProcessor, Integer> productIdTC;
    @javafx.fxml.FXML
    private ComboBox<String> availabilityStatusCB;

    @javafx.fxml.FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");
        availabilityStatusCB.getItems().addAll("Available", "Unavailable", "Out of Stock");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        UpdatedTC.setCellValueFactory(new PropertyValueFactory<>("last_updated"));

    }

    @javafx.fxml.FXML
    public void resetOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateOA(ActionEvent actionEvent) {
    }
}