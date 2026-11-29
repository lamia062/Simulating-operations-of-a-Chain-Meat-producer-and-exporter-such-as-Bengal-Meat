package com.example.forcopy.Sayma_2432033.ProductionManager;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

public class ProductionReportController
{
    @javafx.fxml.FXML
    private DatePicker endDateLocalDate;
    @javafx.fxml.FXML
    private ComboBox<String> batchCMB;
    @javafx.fxml.FXML
    private ComboBox<String> scheduleCMB;
    @javafx.fxml.FXML
    private ComboBox<String>reportTypeCMB;
    @javafx.fxml.FXML
    private DatePicker startDateLocalDate;
    @javafx.fxml.FXML
    private TextArea reportSummaryTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        batchCMB.getItems().addAll("Batch-001","Batch-002","Batch-003");
        scheduleCMB.getItems().addAll("Schedule A","Schedule B","Schedule C");
        reportTypeCMB.getItems().addAll("Daily Report","Weekly Report","Monthly Report");
    }

    @javafx.fxml.FXML
    public void exportButton(ActionEvent actionEvent) {
        System.out.println("Exporting report to Text File");
        System.out.println("Report Content:\n"+ reportSummaryTextArea.getText());
    }

    @javafx.fxml.FXML
    public void generateButton(ActionEvent actionEvent) {
        String batch = batchCMB.getValue();
        String schedule = scheduleCMB.getValue();
        String reportType = reportTypeCMB.getValue();

        if (reportType==null){
            reportSummaryTextArea.setText("Error");
            return;
        }
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {
        batchCMB.setValue(null);
        scheduleCMB.setValue(null);
        reportTypeCMB.setValue(null);
        startDateLocalDate.setValue(null);
        endDateLocalDate.setValue(null);
        reportSummaryTextArea.clear();
    }
}