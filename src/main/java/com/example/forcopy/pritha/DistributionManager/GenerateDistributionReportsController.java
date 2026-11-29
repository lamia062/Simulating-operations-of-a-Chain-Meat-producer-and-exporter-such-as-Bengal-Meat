package com.example.forcopy.pritha.DistributionManager;

import javafx.event.ActionEvent;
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

    @javafx.fxml.FXML
    public void initialize() {

        reportTypeCB.getItems().addAll("Daily Distribution", "Weekly Distribution", "Monthly Distribution", "Delivery Performance");

        reportIdTC.setCellValueFactory(new PropertyValueFactory<>("report_id"));
        reportTypeTC.setCellValueFactory(new PropertyValueFactory<>("report_type"));
        startDateTC.setCellValueFactory(new PropertyValueFactory<>("start_date"));
        endDateTC.setCellValueFactory(new PropertyValueFactory<>("end_date"));

    }

    @javafx.fxml.FXML
    public void exportReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewReportOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void generateReportOA(ActionEvent actionEvent) {
    }
}