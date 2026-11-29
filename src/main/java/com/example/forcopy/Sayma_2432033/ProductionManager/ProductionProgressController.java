package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.modelClass.ProductionProgress;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductionProgressController {
    @javafx.fxml.FXML
    private DatePicker endDateLocalDate;
    @javafx.fxml.FXML
    private TableColumn<ProductionProgress,Integer> batchIDTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionProgress,String> statusTC;
    @javafx.fxml.FXML
    private ComboBox<String> batchCMB;
    @javafx.fxml.FXML
    private TableColumn<ProductionProgress,String> pendingTasksTC;
    @javafx.fxml.FXML
    private ComboBox<String> scheduleCMB;
    @javafx.fxml.FXML
    private TableView<ProductionProgress> progressTableView;
    @javafx.fxml.FXML
    private TableColumn<ProductionProgress,String> completedTasksTC;
    @javafx.fxml.FXML
    private DatePicker startDateLocalDate;

    private ObservableList<ProductionProgress> progressList = FXCollections.observableArrayList();

    @javafx.fxml.FXML
    public void initialize() {
        batchCMB.getItems().addAll("Batch-001","Batch-002","Batch-003");
        scheduleCMB.getItems().addAll("Schedule A","Schedule B","Schedule C");

        batchIDTC.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        pendingTasksTC.setCellValueFactory(new PropertyValueFactory<>("pendingTask"));
        completedTasksTC.setCellValueFactory(new PropertyValueFactory<>("completedTasks");

        progressTableView.setItems(progressList);

    }

    @javafx.fxml.FXML
    public void searchButton(ActionEvent actionEvent) {
        String selectedBatch = batchCMB.getValue();
        if (selectedBatch == null){
            progressTableView.setItems(progressList);
            return;
        }

        ObservableList<ProductionProgress> filterredList = FXCollections.observableArrayList();

        for (ProductionProgress progress: progressList){
            if (String.valueOf(progress.getBatchId()).equals(selectedBatch)){
                filterredList.add(progress);
            }
        }
        progressTableView.setItems(filterredList);

    }


    @javafx.fxml.FXML
    public void refreshButton(ActionEvent actionEvent) {
        batchCMB.setValue(null);
        scheduleCMB.setValue(null);
        startDateLocalDate.setValue(null);
        endDateLocalDate.setValue(null);

        progressTableView.getSelectionModel().clearSelection();
        progressTableView.setItems(progressList);

        System.out.println("Filters Cleared");


    }
}



