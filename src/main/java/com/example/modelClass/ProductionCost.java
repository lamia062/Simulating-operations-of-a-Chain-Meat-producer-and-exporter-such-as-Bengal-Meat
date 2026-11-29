package com.example.modelClass;

import java.time.LocalDate;
import java.util.Objects;

public class ProductionCost {
    private String batchId;
    private double materialCost;
    private double laborCost;
    private double totalCost;
    private LocalDate expenseDate;

    public ProductionCost(String batchId, double materialCost, double laborCost, double totalCost, LocalDate expenseDate) {
        this.batchId = batchId;
        this.materialCost = materialCost;
        this.laborCost = laborCost;
        this.totalCost = totalCost;
        this.expenseDate = expenseDate;
    }

    public String getBatchId() {
        return batchId;
    }

    public double getMaterialCost() {
        return materialCost;
    }

    public double getLaborCost() {
        return laborCost;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setMaterialCost(double materialCost) {
        this.materialCost = materialCost;
    }

    public void setLaborCost(double laborCost) {
        this.laborCost = laborCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    @Override
    public String toString() {
        return "ProductionCost{" +
                "batchId='" + batchId + '\'' +
                ", materialCost=" + materialCost +
                ", laborCost=" + laborCost +
                ", totalCost=" + totalCost +
                ", expenseDate=" + expenseDate +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionCost that = (ProductionCost) o;
        return java.util.Objects.equals(batchId,that.batchId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(batchId);
    }
}
