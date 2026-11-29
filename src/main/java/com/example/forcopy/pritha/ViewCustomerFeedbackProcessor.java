package com.example.forcopy.pritha;

public class ViewCustomerFeedbackProcessor {
    private int feedback_id;
    private String customer_name;
    private String feedback_date;
    private int rating;

    public ViewCustomerFeedbackProcessor(int feedback_id, String customer_name, String feedback_date, int rating) {
        this.feedback_id = feedback_id;
        this.customer_name = customer_name;
        this.feedback_date = feedback_date;
        this.rating = rating;
    }

    public int getFeedback_id() {
        return feedback_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getFeedback_date() {
        return feedback_date;
    }

    public int getRating() {
        return rating;
    }

    public void setFeedback_id(int feedback_id) {
        this.feedback_id = feedback_id;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setFeedback_date(String feedback_date) {
        this.feedback_date = feedback_date;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
