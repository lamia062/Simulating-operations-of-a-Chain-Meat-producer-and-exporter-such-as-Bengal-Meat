package com.example.forcopy.pritha.DistributionManager;

public class ManageDeliveryIssuesProcessor {
    private int issue_id;
    private int delivery_id;
    private String customer_name;
    private String issue_type;
    private String reported_date;
    private String issue_status;

    public ManageDeliveryIssuesProcessor(int issue_id, int delivery_id, String customer_name, String issue_type, String reported_date, String issue_status) {
        this.issue_id = issue_id;
        this.delivery_id = delivery_id;
        this.customer_name = customer_name;
        this.issue_type = issue_type;
        this.reported_date = reported_date;
        this.issue_status = issue_status;
    }

    public int getIssue_id() {
        return issue_id;
    }

    public int getDelivery_id() {
        return delivery_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getIssue_type() {
        return issue_type;
    }

    public String getReported_date() {
        return reported_date;
    }

    public String getIssue_status() {
        return issue_status;
    }

    public void setIssue_id(int issue_id) {
        this.issue_id = issue_id;
    }

    public void setDelivery_id(int delivery_id) {
        this.delivery_id = delivery_id;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setIssue_type(String issue_type) {
        this.issue_type = issue_type;
    }

    public void setReported_date(String reported_date) {
        this.reported_date = reported_date;
    }

    public void setIssue_status(String issue_status) {
        this.issue_status = issue_status;
    }
}
