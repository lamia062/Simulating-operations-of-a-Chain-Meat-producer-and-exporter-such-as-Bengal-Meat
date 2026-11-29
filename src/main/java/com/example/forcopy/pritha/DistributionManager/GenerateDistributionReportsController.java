package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class GenerateDistributionReportsController
{
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private TableColumn<GenerateDistributionReportsProcesssor, Integer> reportIdTC;
    @javafx.fxml.FXML
    private TextField reportIdTF;
    @javafx.fxml.FXML
    private TableView<GenerateDistributionReportsProcesssor> tableView;
    @javafx.fxml.FXML
    private TableColumn<GenerateDistributionReportsProcesssor, String> reportTypeTC;
    @javafx.fxml.FXML
    private ComboBox<String> reportTypeCB;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TableColumn<GenerateDistributionReportsProcesssor,String> startDateTC;
    @javafx.fxml.FXML
    private TableColumn<GenerateDistributionReportsProcesssor, String> endDateTC;

    private final ObservableList<GenerateDistributionReportsProcesssor> reportList =
            FXCollections.observableArrayList();

    private int id = 1;

    @FXML
    public void initialize() {

        reportTypeCB.getItems().addAll("Daily Distribution", "Weekly Distribution", "Monthly Distribution", "Delivery Performance");
        
        reportIdTC.setCellValueFactory(new PropertyValueFactory<>("report_id"));
        reportTypeTC.setCellValueFactory(new PropertyValueFactory<>("report_type"));
        startDateTC.setCellValueFactory(new PropertyValueFactory<>("start_date"));
        endDateTC.setCellValueFactory(new PropertyValueFactory<>("end_date"));
        tableView.setItems(reportList);
    }

    @FXML
    public void generateReportOA(ActionEvent actionEvent) {
        if (reportTypeCB.getValue() == null || startDateDP.getValue() == null || endDateDP.getValue() == null) return;
        reportList.add(new GenerateDistributionReportsProcesssor(
                id++, reportTypeCB.getValue(),
                startDateDP.getValue().toString(), endDateDP.getValue().toString()));
    }

    @FXML
    public void viewReportOA(ActionEvent actionEvent) {
        var row = tableView.getSelectionModel().getSelectedItem();
        if (row == null) return;
        new Alert(Alert.AlertType.INFORMATION, "Report #" + row.getReport_id()
                + "\nType: " + row.getReport_type()
                + "\nFrom: " + row.getStart_date()
                + "\nTo: " + row.getEnd_date()).showAndWait();
    }

    @FXML
    public void exportReportOA(ActionEvent actionEvent) {
        String idText = reportIdTF.getText().trim();
        if (idText.isEmpty()) return;
        tableView.setItems(reportList.filtered(
                r -> String.valueOf(r.getReport_id()).equals(idText)));
    }
}