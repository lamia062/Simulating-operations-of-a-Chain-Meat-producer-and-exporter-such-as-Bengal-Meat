package com.example.forcopy.pritha.DistributionManager;

public class GenerateDistributionReportsProcesssor {
    private int report_id;
    private String report_type;
    private String start_date;
    private String end_date;

    public GenerateDistributionReportsProcesssor(int report_id, String report_type, String start_date, String end_date) {
        this.report_id = report_id;
        this.report_type = report_type;
        this.start_date = start_date;
        this.end_date = end_date;
    }

    public int getReport_id() {
        return report_id;
    }

    public String getReport_type() {
        return report_type;
    }

    public String getStart_date() {
        return start_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setReport_id(int report_id) {
        this.report_id = report_id;
    }

    public void setReport_type(String report_type) {
        this.report_type = report_type;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }
}
