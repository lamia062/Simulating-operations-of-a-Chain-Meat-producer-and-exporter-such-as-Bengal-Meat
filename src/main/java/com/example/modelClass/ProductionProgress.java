package com.example.modelClass;

import java.util.Objects;

public class ProductionProgress {
    private int batchId;
    private String status;
    private String pendingTasks;
    private String completedTasks;

    public ProductionProgress(int batchId, String status, String pendingTasks, String completedTasks) {
        this.batchId = batchId;
        this.status = status;
        this.pendingTasks = pendingTasks;
        this.completedTasks = completedTasks;
    }

    public int getBatchId() {
        return batchId;
    }

    public String getStatus() {
        return status;
    }

    public String getPendingTasks() {
        return pendingTasks;
    }

    public String getCompletedTasks() {
        return completedTasks;
    }

    public void setBatchId(int batchId) {
        this.batchId = batchId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPendingTasks(String pendingTasks) {
        this.pendingTasks = pendingTasks;
    }

    public void setCompletedTasks(String completedTasks) {
        this.completedTasks = completedTasks;
    }

    @Override
    public String toString() {
        return "ProductionProgress{" +
                "batchId=" + batchId +
                ", status='" + status + '\'' +
                ", pendingTasks='" + pendingTasks + '\'' +
                ", completedTasks='" + completedTasks + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionProgress that = (ProductionProgress) o;
        return java.util.Objects.equals(batchId,that.batchId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(batchId);
    }
}
