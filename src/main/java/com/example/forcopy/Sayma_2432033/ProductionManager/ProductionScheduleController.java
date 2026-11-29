package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.modelClass.ProductionSchedule;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ProductionScheduleController
{
    @javafx.fxml.FXML
    private TableColumn<ProductionSchedule,String> scheduleRecordsTC;
    @javafx.fxml.FXML
    private TextField batchDetailsTF;
    @javafx.fxml.FXML
    private TextField targetQualityTF;
    @javafx.fxml.FXML
    private TableColumn<ProductionSchedule,Integer> scheduleIdTC;
    @javafx.fxml.FXML
    private TextField scheduleIdTF;
    @javafx.fxml.FXML
    private TableColumn<ProductionSchedule, LocalDate> dateTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionSchedule,String> batchDetailsTC;
    @javafx.fxml.FXML
    private DatePicker productionDateLocalDate;
    @javafx.fxml.FXML
    private TableView <ProductionSchedule>TableView;

    @javafx.fxml.FXML
    public void initialize() {
        scheduleIdTC.setCellValueFactory(new PropertyValueFactory<>("scheduleId"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        batchDetailsTC.setCellValueFactory(new PropertyValueFactory<>("batchDetails"));
        scheduleIdTC.setCellValueFactory(new PropertyValueFactory<>("recordName"));

        TableView.setItems(schduleList);
    }

    @javafx.fxml.FXML
    public void deleteButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {
        scheduleIdTF.clear();
        batchDetailsTF.clear();
        targetQualityTF.clear();
        productionDateLocalDate.setValue(null);
        TableView.getSelectionModel().clearSelection();
    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {
        ProductionSchedule selectedSchedule = TableView.getSelectionModel().getSelectedItem();
        if (selectedSchedule == null){
            System.out.println("Please Select A Row To Update");
            return;


        }
        try{
            selectedSchedule.setScheduleId(Integer.parseInt(scheduleIdTF.getText()));
            selectedSchedule.setBatchDetails(batchDetailsTF.getText());
            selectedSchedule.setDate(productionDateLocalDate.getValue());

            TableView.refresh();
            clearButton(actionEvent);
        }catch (NumberFormatException e ){
            System.out.println("Error");
        }
    }

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {
        try{
            String scheduleId = scheduleIdTF.getText();
            String batchDetails = batchDetailsTF.getText();
            LocalDate date = productionDateLocalDate.getValue();

            if (scheduleId.isEmpty()|| batchDetails.isEmpty()||date == null){
                System.out.println("Please fill in all fields");
                return;
            }
            int id = Integer.parseInt(scheduleId);
            ProductionSchedule newSchedule = new ProductionSchedule(
                    id ,
                    date,
                    batchDetails
            );

            scheduleList.add(newSchedule);
            clearButton(actionEvent);
        } catch (NumberFormatException e){
            System.out.println("Error");
        }
    }
}