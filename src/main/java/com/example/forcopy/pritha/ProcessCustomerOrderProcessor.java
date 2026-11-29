package com.example.forcopy.pritha;

public class ProcessCustomerOrderProcessor {
    private int order_id;
    private String customer_name;
    private String order_status;
    private String payment_status;
    private String order_date;

    public ProcessCustomerOrderProcessor(int order_id, String customer_name, String order_status, String payment_status, String order_date) {
        this.order_id = order_id;
        this.customer_name = customer_name;
        this.order_status = order_status;
        this.payment_status = payment_status;
        this.order_date = order_date;
    }

    public int getOrder_id() {
        return order_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getOrder_status() {
        return order_status;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public String getOrder_date() {
        return order_date;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public void setOrder_date(String order_date) {
        this.order_date = order_date;
    }
}
