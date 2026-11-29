package com.example.forcopy.pritha;

public class viewRetailnventoryProcessor  {
    private int product_id;
    private String product_name;
    private String category;
    private String stock_status;

    public viewRetailnventoryProcessor(int product_id, String product_name, String category, String stock_status) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.category = category;
        this.stock_status = stock_status;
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

    public String getStock_status() {
        return stock_status;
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

    public void setStock_status(String stock_status) {
        this.stock_status = stock_status;
    }
}
