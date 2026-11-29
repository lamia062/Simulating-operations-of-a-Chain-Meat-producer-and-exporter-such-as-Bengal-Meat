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

import java.time.LocalDate;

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
    private final ObservableList<ManageProductAvailabilityProcessor> productList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        categoryCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");
        availabilityStatusCB.getItems().addAll("Available", "Unavailable", "Out of Stock");

        productIdTC.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        productNameTC.setCellValueFactory(new PropertyValueFactory<>("product_name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        UpdatedTC.setCellValueFactory(new PropertyValueFactory<>("last_updated"));
        tableView.setItems(productList);
    }

    @FXML
    public void updateOA(ActionEvent actionEvent) {
        ManageProductAvailabilityProcessor row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        row.setProduct_name(productNameTF.getText());
        row.setCategory(categoryCB.getValue());
        row.setAvailability_status(availabilityStatusCB.getValue());
        row.setLast_updated(LocalDate.now().toString());
        tableView.refresh();
    }

    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String name = productNameTF.getText().trim().toLowerCase();
        if (name.isEmpty()) return;
        tableView.setItems(productList.filtered(
                r -> r.getProduct_name().toLowerCase().contains(name)));
    }

    @FXML
    public void resetOA(ActionEvent actionEvent) {
        tableView.setItems(productList);
        productNameTF.clear();
        lastUpdatedTC.clear();
        categoryCB.getSelectionModel().clearSelection();
        availabilityStatusCB.getSelectionModel().clearSelection();
    }
}