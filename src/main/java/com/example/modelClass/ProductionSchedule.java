package com.example.modelClass;

import java.time.LocalDate;
import java.util.Objects;

public class ProductionSchedule {
    private int scheduleId;
    private LocalDate date;
    private String batchDetails;


    public ProductionSchedule(int scheduleId, LocalDate date, String batchDetails) {
        this.scheduleId = scheduleId;
        this.date = date;
        this.batchDetails = batchDetails;
    }

    public int getScheduleId() {
        return scheduleId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getBatchDetails() {
        return batchDetails;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setBatchDetails(String batchDetails) {
        this.batchDetails = batchDetails;
    }

    @Override
    public String toString() {
        return "ProductionSchedule{" +
                "scheduleId=" + scheduleId +
                ", date=" + date +
                ", batchDetails='" + batchDetails + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionSchedule that = (ProductionSchedule) o;
        return java.util.Objects.equals(scheduleId,that.scheduleId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(scheduleId);
    }
}
