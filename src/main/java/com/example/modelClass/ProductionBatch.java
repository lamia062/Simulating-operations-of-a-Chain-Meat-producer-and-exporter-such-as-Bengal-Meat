package com.example.modelClass;

import java.time.LocalDate;
import java.util.Objects;

public class ProductionBatch {
    private String batchId;
    private double plannedQuantity;
    private  String productType;
    private String productionType;
    private LocalDate batchDate;

    public ProductionBatch(String batchId, double plannedQuantity, String productType, String productionType, LocalDate batchDate) {
        this.batchId = batchId;
        this.plannedQuantity = plannedQuantity;
        this.productType = productType;
        this.productionType = productionType;
        this.batchDate = batchDate;
    }

    public String getBatchId() {
        return batchId;
    }

    public double getPlannedQuantity() {
        return plannedQuantity;
    }

    public String getProductType() {
        return productType;
    }

    public String getProductionType() {
        return productionType;
    }

    public LocalDate getBatchDate() {
        return batchDate;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setPlannedQuantity(double plannedQuantity) {
        this.plannedQuantity = plannedQuantity;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public void setProductionType(String productionType) {
        this.productionType = productionType;
    }

    public void setBatchDate(LocalDate batchDate) {
        this.batchDate = batchDate;
    }

    @Override
    public String toString() {
        return "ProductionBatch{" +
                "batchId='" + batchId + '\'' +
                ", plannedQuantity=" + plannedQuantity +
                ", productType='" + productType + '\'' +
                ", productionType='" + productionType + '\'' +
                ", batchDate=" + batchDate +
                '}';
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionBatch that = (ProductionBatch) o;
        return java.util.Objects.equals(batchId,that.batchId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(batchId);
    }

}
