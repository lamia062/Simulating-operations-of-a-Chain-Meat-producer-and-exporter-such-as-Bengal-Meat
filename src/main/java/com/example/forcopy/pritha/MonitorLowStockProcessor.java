package com.example.forcopy.pritha;

public class MonitorLowStockProcessor {
    private int product_id;
    private String product_name;
    private String category;
    private int minimum_stock;

    public int getProduct_id() {
        return product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public String getCategory() {
        return category;
    }

    public int getMinimum_stock() {
        return minimum_stock;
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

    public void setMinimum_stock(int minimum_stock) {
        this.minimum_stock = minimum_stock;
    }

    public MonitorLowStockProcessor(int product_id, String product_name, String category, int minimum_stock) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.category = category;
        this.minimum_stock = minimum_stock;


    }
}
