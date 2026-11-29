package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.Model.ProductionBatch;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

import static javafx.scene.input.KeyCode.O;

public class ProductionBatchController {
    @javafx.fxml.FXML
    private ComboBox<String> productTypeCMB;
    @javafx.fxml.FXML
    private TextField batchIdTF;
    @javafx.fxml.FXML
    private TableView<ProductionBatch> batchTableView;
    @javafx.fxml.FXML
    private TextField plannedQuantityTF;
    @javafx.fxml.FXML
    private ComboBox<String> productionTypeCMB;
    @javafx.fxml.FXML
    private DatePicker productionScheduleLocalDate;
    @javafx.fxml.FXML
    private TableColumn<ProductionBatch, LocalDate> batchDateTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionBatch, String> productTypeTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionBatch, String> batchIdTC;
    @javafx.fxml.FXML
    private TableColumn<ProductionBatch, Double> plannedQuantityTC;


    private ObservableList<ProductionBatch> batchList;


    @javafx.fxml.FXML
    public void initialize() {

        batchList = FXCollections.observableArrayList();
        productTypeCMB.getItems().addAll("Beef", "Mutton", "Chicken");
        productionTypeCMB.getItems().addAll("Standard", "Premium", "Organic");

        batchIdTC.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        plannedQuantityTC.setCellValueFactory(new PropertyValueFactory<>("plannedQuantity"));
        productTypeTC.setCellValueFactory(new PropertyValueFactory<>("productType"));
        batchDateTC.setCellValueFactory(new PropertyValueFactory<>("batchDate"));

        batchTableView.setItems(batchList);

    }

    @javafx.fxml.FXML
    public void deleteButton(ActionEvent actionEvent) {
        ProductionBatch selectedBatch = batchTableView.getSelectionModel().getSelectedItem();
        if (selectedBatch != null) {

            batchList.remove(selectedBatch);

            plannedQuantityTF.clear();
            batchIdTF.clear();
            productTypeCMB.setValue(null);
            productionTypeCMB.setValue(null);
            productionScheduleLocalDate.setValue(null);

        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("no selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a batch from the table to delete ");
            alert.showAndWait();


        }

    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {

        batchIdTF.clear();
        ;
        plannedQuantityTF.clear();

        productTypeCMB.setValue(null);
        productTypeCMB.setValue(null);

        productionScheduleLocalDate.setValue(null);

        batchTableView.getSelectionModel().clearSelection();
    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {

        ProductionBatch selectedBatch = batchTableView.getSelectionModel().getSelectedItem();

        if (selectedBatch == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("no selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a batch from the table to delete ");
            alert.showAndWait();
        }
        try {
            String newId = batchIdTF.getText();
            double newQty = Double.parseDouble(plannedQuantityTF.getText());
            String newProductType = productTypeCMB.getValue();
            String newProductionType = productionTypeCMB.getValue();
            LocalDate newDate = productionScheduleLocalDate.getValue();


            if (newId.isEmpty()) {
                System.out.println("Batch Id Cannot br empty . Please Select The Batch Id");
                return;


            }
            selectedBatch.setBatchId(newId);
            selectedBatch.setPlannedQuantity(newQty);
            selectedBatch.setProductType(newProductType);
            selectedBatch.setProductionType(newProductionType);
            selectedBatch.setBatchDate(newDate);


            batchTableView.refresh();
            clearButton(actionEvent);

        } catch (NumberFormatException e) {
            System.out.println("Planned Quantity Must Be a Valid Number");

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("no selection");
            alert.setHeaderText(null);
            alert.setContentText("Please select a batch from the table to delete ");
            alert.showAndWait();

        }


    @javafx.fxml.FXML
    public void addButton(ActionEvent actionEvent) {
            String id = batchIdTF.getText();
            String productType= productTypeCMB.getValue();
            String productionType = productionTypeCMB.getValue();
            String qualityStr = plannedQuantityTF.getText();
            LocalDate date = productionScheduleLocalDate.getValue();

            if (id.isEmpty()|| qualityStr.isEmpty()|| productType==null || date == null){
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("no selection");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in all required fields (Ex: Id , Product Type ,Production Type, Quality And Date ");
                alert.showAndWait();
                return;
            }

            try {
                double quality = Double.parseDouble(quality);
                ProductionBatch newBatch = new ProductionBatch(id,quality,productType,productionType,date);

                batchList.add(newBatch);

            }catch (NumberFormatException e) {
                System.out.println("Planned Quantity Must Be a Valid Number");

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("no selection");
                alert.setHeaderText(null);
                alert.setContentText("Quantity must be a valid Number ");
                alert.showAndWait();



        }


        }
    }