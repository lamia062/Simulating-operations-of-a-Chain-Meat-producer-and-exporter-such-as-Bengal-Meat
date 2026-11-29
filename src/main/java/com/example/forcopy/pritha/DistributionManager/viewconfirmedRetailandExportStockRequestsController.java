package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.control.cell.PropertyValueFactory;

public class viewconfirmedRetailandExportStockRequestsController
{
    @javafx.fxml.FXML
    private TableView<viewconfirmedRetailandExportStockRequestsProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<viewconfirmedRetailandExportStockRequestsProcessor, String> customerNameTC;
    @javafx.fxml.FXML
    private TableColumn<viewconfirmedRetailandExportStockRequestsProcessor, String> requestTypeTC;
    @javafx.fxml.FXML
    private ComboBox<String> requestTypeCB;
    @javafx.fxml.FXML
    private DatePicker requestDateDP;
    @javafx.fxml.FXML
    private TextField customerNameTF;
    @javafx.fxml.FXML
    private TableColumn<viewconfirmedRetailandExportStockRequestsProcessor, Integer> quantityTC;
    @javafx.fxml.FXML
    private TextField RequestIdTF;
    @javafx.fxml.FXML
    private TableColumn<viewconfirmedRetailandExportStockRequestsProcessor, Integer> requestIdTC;

    private final ObservableList<viewconfirmedRetailandExportStockRequestsProcessor> requestList =
            FXCollections.observableArrayList();


    @javafx.fxml.FXML
    public void initialize() {


        requestTypeCB.getItems().addAll("Retail", "Export");

        requestIdTC.setCellValueFactory(new PropertyValueFactory<>("request_id"));
        requestTypeTC.setCellValueFactory(new PropertyValueFactory<>("request_type"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        quantityTC.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        tableView.setItems(requestList);
    }
    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String idText = RequestIdTF.getText().trim();
        if (idText.isEmpty()) return;
        ObservableList<viewconfirmedRetailandExportStockRequestsProcessor> filtered = FXCollections.observableArrayList();
        for (viewconfirmedRetailandExportStockRequestsProcessor item : requestList)
            if (String.valueOf(item.getRequest_id()).equals(idText)) filtered.add(item);
        tableView.setItems(filtered);
    }

    @FXML
    public void viewDetailsOA(ActionEvent actionEvent) {
        var row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        new Alert(Alert.AlertType.INFORMATION, "Type: " + row.getRequest_type() + "\nCustomer: " + row.getCustomer_name() + "\nQuantity: " + row.getQuantity() + "\nDate: " + row.getRequest_date()).showAndWait();
    }

    @FXML
    public void refreshOA(ActionEvent actionEvent) {
        tableView.setItems(requestList);
        RequestIdTF.clear();
        customerNameTF.clear();
        requestTypeCB.getSelectionModel().clearSelection();
        requestDateDP.setValue(null);
    }
}