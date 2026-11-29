package com.example.forcopy.pritha.DistributionManager;

public class ScheduleProductDeliveriesProcessor {
    private int schedule_id;
    private int order_id;
    private String product_name;
    private String customer_name;
    private String delivery_date;
    private String delivery_status;
    private String driver_name;

    public ScheduleProductDeliveriesProcessor(int schedule_id, int order_id, String product_name, String customer_name, String delivery_date, String delivery_status, String driver_name) {
        this.schedule_id = schedule_id;
        this.order_id = order_id;
        this.product_name = product_name;
        this.customer_name = customer_name;
        this.delivery_date = delivery_date;
        this.delivery_status = delivery_status;
        this.driver_name = driver_name;
    }

    public int getSchedule_id() {
        return schedule_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getDelivery_date() {
        return delivery_date;
    }

    public String getDelivery_status() {
        return delivery_status;
    }

    public String getDriver_name() {
        return driver_name;
    }

    public void setSchedule_id(int schedule_id) {
        this.schedule_id = schedule_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setDelivery_date(String delivery_date) {
        this.delivery_date = delivery_date;
    }

    public void setDelivery_status(String delivery_status) {
        this.delivery_status = delivery_status;
    }

    public void setDriver_name(String driver_name) {
        this.driver_name = driver_name;
    }
}
