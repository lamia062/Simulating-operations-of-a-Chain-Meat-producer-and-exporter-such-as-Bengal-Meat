package com.example.forcopy.Sayma_2432033.ProductionManager;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class ProductionCapacityController
{
    @javafx.fxml.FXML
    private TextField utilizationTf;
    @javafx.fxml.FXML
    private TextField totalCapacityTF;
    @javafx.fxml.FXML
    private TextField scheduleLoadTF;
    @javafx.fxml.FXML
    private ComboBox<String> facilityCMB;
    @javafx.fxml.FXML
    private DatePicker productionDateLocalDate;

    @javafx.fxml.FXML
    public void initialize() {
        facilityCMB.getItems().addAll("Facility A", "Facility B","Facility C");
        productionDateLocalDate.setValue(java.time.LocalDate.now());
    }

    @javafx.fxml.FXML
    public void refreshButton(ActionEvent actionEvent) {
        utilizationTf.clear();
        totalCapacityTF.clear();
        scheduleLoadTF.clear();
        facilityCMB.setValue(null);
        productionDateLocalDate.setValue(null);
    }

    @javafx.fxml.FXML
    public void calculateButton(ActionEvent actionEvent) {

        try{
            String facility = facilityCMB.getValue();
            String totalCapacityStr= totalCapacityTF.getText();
            String scheduleLoadStr= scheduleLoadTF.getText();


            if (totalCapacityStr.isEmpty()|| scheduleLoadStr.isEmpty()){
                System.out.println("Please Enter Both Total Capacity And Schedule");
                return;
                double totalCapacity = Double.parseDouble(totalCapacityStr);
                double scheduleLoad = Double.parseDouble(scheduleLoadStr);
                 if (totalCapacity>0){
                     double utilization = (scheduleLoad/totalCapacity)*100;

                 }

            }
        }
    }
}