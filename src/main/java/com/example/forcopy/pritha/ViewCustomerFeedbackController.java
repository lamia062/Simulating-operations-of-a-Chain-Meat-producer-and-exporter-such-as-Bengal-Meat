package com.example.forcopy.pritha;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewCustomerFeedbackController
{
    @javafx.fxml.FXML
    private DatePicker feedbackDateDP;
    @javafx.fxml.FXML
    private TableColumn<ViewCustomerFeedbackProcessor, Integer> ratingTC;
    @javafx.fxml.FXML
    private ComboBox<String> feedbackRatingCB;
    @javafx.fxml.FXML
    private TableColumn<ViewCustomerFeedbackProcessor, Integer> FeedbackIdTC;
    @javafx.fxml.FXML
    private TableView<ViewCustomerFeedbackProcessor> tableView;
    @javafx.fxml.FXML
    private TableColumn<ViewCustomerFeedbackProcessor, String> customerNameTC;
    @javafx.fxml.FXML
    private TableColumn<ViewCustomerFeedbackProcessor, String> customerTC;
    @javafx.fxml.FXML
    private TableColumn<ViewCustomerFeedbackProcessor, String> feedbackDateTC;

    @javafx.fxml.FXML
    public void initialize() {

        feedbackRatingCB.getItems().addAll("1 Star", "2 Stars", "3 Stars", "4 Stars", "5 Stars");

        FeedbackIdTC.setCellValueFactory(new PropertyValueFactory<>("feedback_id"));
        customerNameTC.setCellValueFactory(new PropertyValueFactory<>("customer_name"));
        feedbackDateTC.setCellValueFactory(new PropertyValueFactory<>("feedback_date"));
        ratingTC.setCellValueFactory(new PropertyValueFactory<>("rating"));

    }

    @javafx.fxml.FXML
    public void viewDetailsOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearOA(ActionEvent actionEvent) {
    }
}