package com.example.forcopy.pritha.DistributionManager;

public class viewconfirmedRetailandExportStockRequestsProcessor {
    private int request_id;
    private String request_type;
    private String customer_name;
    private int quantity;
    private String request_date;

    public viewconfirmedRetailandExportStockRequestsProcessor(int request_id, String request_type, String customer_name, int quantity, String request_date) {
        this.request_id = request_id;
        this.request_type = request_type;
        this.customer_name = customer_name;
        this.quantity = quantity;
        this.request_date = request_date;
    }

    public int getRequest_id() {
        return request_id;
    }

    public String getRequest_type() {
        return request_type;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getRequest_date() {
        return request_date;
    }

    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }

    public void setRequest_type(String request_type) {
        this.request_type = request_type;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setRequest_date(String request_date) {
        this.request_date = request_date;
    }
}
