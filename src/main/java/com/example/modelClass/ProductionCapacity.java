package com.example.modelClass;

import java.util.Objects;

public class ProductionCapacity {
    private String facility;
    private double totalCapacity;
    private double scheduleLoad ;
    private double utilization;

    public ProductionCapacity(String facility, double totalCapacity, double scheduleLoad, double utilization) {
        this.facility = facility;
        this.totalCapacity = totalCapacity;
        this.scheduleLoad = scheduleLoad;
        this.utilization = utilization;
    }

    public String getFacility() {
        return facility;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getScheduleLoad() {
        return scheduleLoad;
    }

    public double getUtilization() {
        return utilization;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }

    public void setTotalCapacity(double totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public void setScheduleLoad(double scheduleLoad) {
        this.scheduleLoad = scheduleLoad;
    }

    public void setUtilization(double utilization) {
        this.utilization = utilization;
    }

    @Override
    public String toString() {
        return "ProductionCapacity{" +
                "facility='" + facility + '\'' +
                ", totalCapacity=" + totalCapacity +
                ", scheduleLoad=" + scheduleLoad +
                ", utilization=" + utilization +
                '}';
    }


    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionCapacity that = (ProductionCapacity) o;
        return java.util.Objects.equals(facility,that.facility);

    }
    @Override
    public int hashCode(){
        return Objects.hash(facility);
    }
}
