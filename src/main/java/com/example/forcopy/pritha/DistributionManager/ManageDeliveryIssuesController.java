package com.example.forcopy.pritha.DistributionManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ManageDeliveryIssuesController
{
    @javafx.fxml.FXML
    private ComboBox<String> issueStatusCB;
    @javafx.fxml.FXML
    private TextField issueIdTF;
    @javafx.fxml.FXML
    private TableView<ManageDeliveryIssuesProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ManageDeliveryIssuesProcessor, String> customerNameTC;
    @javafx.fxml.FXML
    private TableColumn<ManageDeliveryIssuesProcessor, String> reportedDateTC;
    @javafx.fxml.FXML
    private TableColumn<ManageDeliveryIssuesProcessor, Integer> issueIdTC;
    @javafx.fxml.FXML
    private TableColumn<ManageDeliveryIssuesProcessor, String> issueTypeTC;
    @javafx.fxml.FXML
    private TextField driveryIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> issueTypeCB;

    private final ObservableList<ManageDeliveryIssuesProcessor> issueList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        issueTypeCB.getItems().addAll("Late Delivery", "Damaged Product", "Wrong Product", "Missing Product");
        issueStatusCB.getItems().addAll("Pending", "Under Review", "Resolved");

        issueIdTC.setCellValueFactory(new PropertyValueFactory<>("issue_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        issueTypeTC.setCellValueFactory(new PropertyValueFactory<>("issue_type"));
        reportedDateTC.setCellValueFactory(new PropertyValueFactory<>("reported_date"));
        tableView.setItems(issueList);
    }

    @FXML
    public void addIssueOA(ActionEvent actionEvent) {
        if (issueTypeCB.getValue() == null || issueStatusCB.getValue() == null) return;
        issueList.add(new ManageDeliveryIssuesProcessor(
                issueList.size() + 1,
                Integer.parseInt(driveryIdTF.getText().trim()),
                "",
                issueTypeCB.getValue(),
                LocalDate.now().toString(),
                issueStatusCB.getValue()));
    }

    @FXML
    public void updateStatusOA(ActionEvent actionEvent) {
        var row = tableView.getSelectionModel().getSelectedItem();
        if (row == null || issueStatusCB.getValue() == null) return;
        row.setIssue_status(issueStatusCB.getValue());
        tableView.refresh();
    }

    @FXML
    public void searchOA(ActionEvent actionEvent) {
        String id = issueIdTF.getText().trim();
        if (id.isEmpty()) return;
        tableView.setItems(issueList.filtered(
                r -> String.valueOf(r.getIssue_id()).equals(id)));
    }
}
