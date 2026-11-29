package com.example.forcopy.pritha;

import java.time.LocalDate;

public class GenerateDailySalesReportProcessor {
    private String report_date;
    private int total_orders;
    private double total_sales;
    private String payment_method;
    private double total_amount;
    private String order_id;
    private String product_name;
    private LocalDate sale_date;

    public GenerateDailySalesReportProcessor(String report_date, int total_orders, double total_sales, String payment_method, double total_amount, String order_id, String product_name, LocalDate sale_date) {
        this.report_date = report_date;
        this.total_orders = total_orders;
        this.total_sales = total_sales;
        this.payment_method = payment_method;
        this.total_amount = total_amount;
        this.order_id = order_id;
        this.product_name = product_name;
        this.sale_date = sale_date;
    }

    public String getReport_date() {
        return report_date;
    }

    public int getTotal_orders() {
        return total_orders;
    }

    public double getTotal_sales() {
        return total_sales;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public String getOrder_id() {
        return order_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public LocalDate getSale_date() {
        return sale_date;
    }

    public void setReport_date(String report_date) {
        this.report_date = report_date;
    }

    public void setTotal_orders(int total_orders) {
        this.total_orders = total_orders;
    }

    public void setTotal_sales(double total_sales) {
        this.total_sales = total_sales;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setSale_date(LocalDate sale_date) {
        this.sale_date = sale_date;
    }
}
