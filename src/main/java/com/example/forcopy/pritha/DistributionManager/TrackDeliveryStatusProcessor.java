package com.example.forcopy.pritha.DistributionManager;

public class TrackDeliveryStatusProcessor {
    private int delivery_id;
    private int order_id;
    private String delivery_date;
    private String driver_name;
    private String vehicle_number;
    private String delivery_status;

    public TrackDeliveryStatusProcessor(int delivery_id, int order_id, String delivery_date, String driver_name, String vehicle_number, String delivery_status) {
        this.delivery_id = delivery_id;
        this.order_id = order_id;
        this.delivery_date = delivery_date;
        this.driver_name = driver_name;
        this.vehicle_number = vehicle_number;
        this.delivery_status = delivery_status;
    }

    public int getDelivery_id() {
        return delivery_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public String getDelivery_date() {
        return delivery_date;
    }

    public String getDriver_name() {
        return driver_name;
    }

    public String getVehicle_number() {
        return vehicle_number;
    }

    public String getDelivery_status() {
        return delivery_status;
    }

    public void setDelivery_id(int delivery_id) {
        this.delivery_id = delivery_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public void setDelivery_date(String delivery_date) {
        this.delivery_date = delivery_date;
    }

    public void setDriver_name(String driver_name) {
        this.driver_name = driver_name;
    }

    public void setVehicle_number(String vehicle_number) {
        this.vehicle_number = vehicle_number;
    }

    public void setDelivery_status(String delivery_status) {
        this.delivery_status = delivery_status;
    }
}
