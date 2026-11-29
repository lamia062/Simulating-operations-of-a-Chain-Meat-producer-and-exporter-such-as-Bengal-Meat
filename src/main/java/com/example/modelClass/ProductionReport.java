package com.example.modelClass;

import java.time.LocalDate;
import java.util.Objects;

public class ProductionReport {

    private String reportType;
    private String batchId;
    private String schedule;
    private String summaryText;
    private LocalDate startDate;
    private LocalDate endDare;

    public ProductionReport(String reportType, String batchId, String schedule, String summaryText, LocalDate startDate, LocalDate endDare) {
        this.reportType = reportType;
        this.batchId = batchId;
        this.schedule = schedule;
        this.summaryText = summaryText;
        this.startDate = startDate;
        this.endDare = endDare;
    }

    public String getReportType() {
        return reportType;
    }

    public String getBatchId() {
        return batchId;
    }

    public String getSchedule() {
        return schedule;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDare() {
        return endDare;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDare(LocalDate endDare) {
        this.endDare = endDare;
    }

    @Override
    public String toString() {
        return "ProductionReport{" +
                "reportType='" + reportType + '\'' +
                ", batchId='" + batchId + '\'' +
                ", schedule='" + schedule + '\'' +
                ", summaryText='" + summaryText + '\'' +
                ", startDate=" + startDate +
                ", endDare=" + endDare +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionReport that = (ProductionReport) o;
        return java.util.Objects.equals(batchId,that.batchId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(batchId);
    }
}
