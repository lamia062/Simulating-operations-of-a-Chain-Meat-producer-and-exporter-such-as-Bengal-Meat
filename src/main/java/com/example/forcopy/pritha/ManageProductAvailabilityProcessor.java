package com.example.forcopy.pritha;

public class ManageProductAvailabilityProcessor {
    private int product_id;
    private String product_name;
    private String category;
    private String availability_status;
    private String last_updated;

    public ManageProductAvailabilityProcessor(int product_id, String product_name, String category, String availability_status, String last_updated) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.category = category;
        this.availability_status = availability_status;
        this.last_updated = last_updated;
    }

    public int getProduct_id() {
        return product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public String getCategory() {
        return category;
    }

    public String getAvailability_status() {
        return availability_status;
    }

    public String getLast_updated() {
        return last_updated;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAvailability_status(String availability_status) {
        this.availability_status = availability_status;
    }

    public void setLast_updated(String last_updated) {
        this.last_updated = last_updated;
    }
}
