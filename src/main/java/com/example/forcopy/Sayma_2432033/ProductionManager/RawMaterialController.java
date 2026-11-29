package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.modelClass.RawMaterial;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class RawMaterialController
{
    @javafx.fxml.FXML
    private TextField AllocationQuantity;
    @javafx.fxml.FXML
    private TextField availableQuantityTF;
    @javafx.fxml.FXML
    private ComboBox<String> materialCMB;
    @javafx.fxml.FXML
    private ComboBox<String> selectedBatchCMB;

    private ObservableList<RawMaterial> inventoryList = FXCollections.observableArrayList();
    private ObservableList<RawMaterial> allocationsList = FXCollections.observableArrayList();
    @javafx.fxml.FXML
    private TableColumn<RawMaterial,String> allocationsTC;
    @javafx.fxml.FXML
    private TableColumn<RawMaterial,String> inventoryTC;
    @javafx.fxml.FXML
    private TableView<RawMaterial> AllocationsTableView;
    @javafx.fxml.FXML
    private TableView<RawMaterial> TableView;


    @javafx.fxml.FXML
    public void initialize() {

        materialCMB.getItems().addAll("Beef","Chicken","Mutton");
        selectedBatchCMB.getItems().addAll("Batch-001","Batch-002","Batch-3");

        inventoryTC.setCellValueFactory(new PropertyValueFactory<>("Material Name"));
        allocationsTC.setCellValueFactory(new PropertyValueFactory<>("Material Name"));

        TableView.setItems(inventoryList);
        AllocationsTableView.setItems(allocationsList);

        inventoryList.addAll(
                new RawMaterial("Beef",600.0),
                new RawMaterial("Chicken",400.0),
                new RawMaterial("Mutton",700.0)

        );
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {
        materialCMB.setValue(null);
        selectedBatchCMB.setValue(null);


        if (availableQuantityTF != null ) availableQuantityTF.clear();
        if (AllocationQuantity != null) AllocationQuantity.clear();
    }

    @javafx.fxml.FXML
    public void refreshButton(ActionEvent actionEvent) {
        inventoryList.clear();
        inventoryList.addAll(
                new RawMaterial("Beef",600.0),
                new RawMaterial("Chicken",400.0),
                new RawMaterial("Mutton",700.0)
        );
        clearButton(actionEvent);
    }

    @javafx.fxml.FXML
    public void allocateButton(ActionEvent actionEvent) {
        System.out.println("Allocate Button Clicked");
    }
}