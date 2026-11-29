package com.example.forcopy.pritha.DistributionManager;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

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

    @javafx.fxml.FXML
    public void initialize() {


        issueTypeCB.getItems().addAll("Late Delivery", "Damaged Product", "Wrong Product", "Missing Product");
        issueStatusCB.getItems().addAll("Pending", "Under Review", "Resolved");

        issueIdTC.setCellValueFactory(new PropertyValueFactory<>("issue_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        issueTypeTC.setCellValueFactory(new PropertyValueFactory<>("issue_type"));
        reportedDateTC.setCellValueFactory(new PropertyValueFactory<>("reported_date"));

    }

    @javafx.fxml.FXML
    public void updateStatusOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void addIssueOA(ActionEvent actionEvent) {
    }
}