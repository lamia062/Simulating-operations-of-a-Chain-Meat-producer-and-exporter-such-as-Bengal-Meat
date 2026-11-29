package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.modelClass.ProductionTask;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductionTaskController
{
    @javafx.fxml.FXML
    private ComboBox<String> selectBatchCMB;
    @javafx.fxml.FXML
    private DatePicker deadlineLocalDate;
    @javafx.fxml.FXML
    private TextArea instructionsTA;
    @javafx.fxml.FXML
    private ComboBox<String> taskTypeCMB;
    @javafx.fxml.FXML
    private ComboBox<String> teamCMB;

    private ObservableList <ProductionTask> taskList = FXCollections.observableArrayList();
    @javafx.fxml.FXML
    private TableColumn<ProductionTask,String> deadlineTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionTask,String> assignedTeamTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionTask,String> taskTypeTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionTask,String> taskIdTC;
    @javafx.fxml.FXML
    private TableView<ProductionTask> TableView;


    @javafx.fxml.FXML
    public void initialize() {
        selectBatchCMB.getItems().addAll("Batch-001","Batch-002","Batch-003");
        taskTypeCMB.getItems().addAll("Cutting","Quality Check","Processing");
        teamCMB.getItems().addAll("Team A","Team B","Team C");

        taskIdTC.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        taskTypeTC.setCellValueFactory(new PropertyValueFactory<>("taskType"));
        assignedTeamTC.setCellValueFactory(new PropertyValueFactory<>("assignedTeam"));
        deadlineTC.setCellValueFactory(new PropertyValueFactory<>("deadline"));
        TableView.setItems(taskList);
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {

        selectBatchCMB.setValue(null);
        deadlineLocalDate.setValue(null);
        instructionsTA.clear();
        taskTypeCMB.setValue(null);
        teamCMB.setValue(null);
        TableView.getSelectionModel().clearSelection();

    }

    @javafx.fxml.FXML
    public void assignTaskButton(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {

    }
}