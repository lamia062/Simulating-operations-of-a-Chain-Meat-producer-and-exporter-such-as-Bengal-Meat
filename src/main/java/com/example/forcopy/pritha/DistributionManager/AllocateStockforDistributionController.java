package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class AllocateStockforDistributionController
{
    @javafx.fxml.FXML
    private TableColumn<AllocationStockforDistributionProcessor, String>  distributionDateTC;
    @javafx.fxml.FXML
    private TextField availableStockTF;
    @javafx.fxml.FXML
    private ComboBox<String> productNameCB;
    @javafx.fxml.FXML
    private TableColumn<AllocationStockforDistributionProcessor, Integer> allocationQuantityTC;
    @javafx.fxml.FXML
    private TableColumn<AllocationStockforDistributionProcessor, String>  allocationStatusTC;
    @javafx.fxml.FXML
    private TableView<AllocationStockforDistributionProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<AllocationStockforDistributionProcessor, Integer> allocationIDTC;
    @javafx.fxml.FXML
    private TextField allocationIdTF;
    @javafx.fxml.FXML
    private DatePicker distributionDateDP;;
    @FXML
    private TextField allocationQuantityTF;


    private final ObservableList<AllocationStockforDistributionProcessor> allocationList =
            FXCollections.observableArrayList();

    private int id = 1;

    @FXML
    public void initialize() {

        productNameCB.getItems().addAll("Beef", "Chicken", "Mutton", "Processed Meat");

        allocationIDTC.setCellValueFactory(new PropertyValueFactory<>("allocation_id"));
        allocationQuantityTC.setCellValueFactory(new PropertyValueFactory<>("allocation_quantity"));
        distributionDateTC.setCellValueFactory(new PropertyValueFactory<>("distribution_date"));
        allocationStatusTC.setCellValueFactory(new PropertyValueFactory<>("allocation_status"));
        tableView.setItems(allocationList);
    }

    @FXML
    public void allocateStockOA(ActionEvent e) {
        String p = productNameCB.getValue();
        String t = allocationQuantityTF.getText();
        LocalDate d = distributionDateDP.getValue();
        if (p == null || t.isBlank() || d == null) return;
        int q = Integer.parseInt(t.trim());
        allocationList.add(new AllocationStockforDistributionProcessor(
                id++, p, getStock(p), q, d.toString(), "Pending"));
    }

    @FXML
    public void updateAllocationOA(ActionEvent e) {
        var r = tableView.getSelectionModel().getSelectedItem();
        if (r == null) return;
        r.setProduct_name(productNameCB.getValue());
        r.setAllocation_quantity(Integer.parseInt(allocationQuantityTF.getText().trim()));
        r.setDistribution_date(distributionDateDP.getValue().toString());
        r.setAllocation_status("Updated");
        tableView.refresh();
    }

    @FXML
    public void searchOA(ActionEvent e) {
        String idText = allocationIdTF.getText().trim();
        if (idText.isEmpty()) return;
        tableView.setItems(allocationList.filtered(
                r -> String.valueOf(r.getAllocation_id()).equals(idText)));
    }

    private int getStock(String p) {
        return switch (p) {
            case "Beef" -> 100; case "Chicken" -> 150;
            case "Mutton" -> 80; case "Processed Meat" -> 60; default -> 0;
        };
    }
}