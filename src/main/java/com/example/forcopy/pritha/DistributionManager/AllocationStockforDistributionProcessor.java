package com.example.forcopy.pritha.DistributionManager;

import java.time.LocalDate;

public class AllocationStockforDistributionProcessor {
    private int allocation_id;
    private String product_name;
    private int available_stock;
    private int allocation_quantity;
    private String distribution_date;
    private String allocation_status;

    public AllocationStockforDistributionProcessor(int allocation_id, String product_name, int available_stock, int allocation_quantity, String distribution_date, String allocation_status) {
        this.allocation_id = allocation_id;
        this.product_name = product_name;
        this.available_stock = available_stock;
        this.allocation_quantity = allocation_quantity;
        this.distribution_date = distribution_date;
        this.allocation_status = allocation_status;
    }

    public int getAllocation_id() {
        return allocation_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public int getAvailable_stock() {
        return available_stock;
    }

    public int getAllocation_quantity() {
        return allocation_quantity;
    }

    public String getDistribution_date() {
        return distribution_date;
    }

    public String getAllocation_status() {
        return allocation_status;
    }

    public void setAllocation_id(int allocation_id) {
        this.allocation_id = allocation_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setAvailable_stock(int available_stock) {
        this.available_stock = available_stock;
    }

    public void setAllocation_quantity(int allocation_quantity) {
        this.allocation_quantity = allocation_quantity;
    }

    public void setDistribution_date(String distribution_date) {
        this.distribution_date = distribution_date;
    }

    public void setAllocation_status(String allocation_status) {
        this.allocation_status = allocation_status;
    }
}
