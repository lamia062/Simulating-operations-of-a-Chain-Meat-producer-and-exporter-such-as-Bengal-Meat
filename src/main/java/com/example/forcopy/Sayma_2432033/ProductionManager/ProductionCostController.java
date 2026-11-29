package com.example.forcopy.Sayma_2432033.ProductionManager;

import com.example.modelClass.ProductionCost;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class ProductionCostController
{
    @javafx.fxml.FXML
    private TextArea decriptionTextArea;
    @javafx.fxml.FXML
    private TextField totalCostTF;
    @javafx.fxml.FXML
    private DatePicker expenseDateLocalDate;
    @javafx.fxml.FXML
    private ComboBox<String> batchCMB;
    @javafx.fxml.FXML
    private TextField materialCostTF;
    @javafx.fxml.FXML
    private TextField laborCostTF;
    @javafx.fxml.FXML
    private TableColumn<ProductionCost,String> costRecordsTC;
    @javafx.fxml.FXML
    private TableView<ProductionCost> tableView;

    @javafx.fxml.FXML
    public void initialize() {

        batchCMB.getItems().addAll("Batch-001","Batch-002","Batch-003");
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {
        batchCMB.setValue(null);
        materialCostTF.clear();
        laborCostTF.clear();
        expenseDateLocalDate.setValue(null);
    }

    @javafx.fxml.FXML
    public void calculateButton(ActionEvent actionEvent) {
        try{

        double material = Double.parseDouble(materialCostTF.getText());
        double labor = Double.parseDouble(laborCostTF.getText());
        double total = material + labor;
        totalCostTF.setText(String.valueOf(total));
        }catch (NullPointerException e ){
            totalCostTF.setText("Invalid");
        }

}

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {
        try{
            String batchId =batchCMB.getValue();
            double materialCost = Double.parseDouble(materialCostTF.getText());
            double laborCost = Double.parseDouble(laborCostTF.getText());
            java.time.LocalDate expenseDate = expenseDateLocalDate.getValue();

            if (batchId == null || expenseDate == null){
                System.out.println("Please Select a Batch And Date");
                return;
            }
            clearButton(actionEvent);
            System.out.println("Cost Saved Successfully");

        }catch (NumberFormatException e){
            System.out.println("Error: Costs Must Be Valid Numbers");
        }
    }
}