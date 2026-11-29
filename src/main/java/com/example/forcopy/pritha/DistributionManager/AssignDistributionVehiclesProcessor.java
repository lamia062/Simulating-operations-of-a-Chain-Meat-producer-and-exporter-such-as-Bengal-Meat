package com.example.forcopy.pritha.DistributionManager;

public class AssignDistributionVehiclesProcessor {
    private int assignment_id;
    private String vehicle_number;
    private String vehicle_type;
    private String driver_name;
    private String vehicle_status;

    public AssignDistributionVehiclesProcessor(int assignment_id, String vehicle_number, String vehicle_type, String driver_name, String vehicle_status) {
        this.assignment_id = assignment_id;
        this.vehicle_number = vehicle_number;
        this.vehicle_type = vehicle_type;
        this.driver_name = driver_name;
        this.vehicle_status = vehicle_status;
    }

    public int getAssignment_id() {
        return assignment_id;
    }

    public String getVehicle_number() {
        return vehicle_number;
    }

    public String getVehicle_type() {
        return vehicle_type;
    }

    public String getDriver_name() {
        return driver_name;
    }

    public String getVehicle_status() {
        return vehicle_status;
    }

    public void setAssignment_id(int assignment_id) {
        this.assignment_id = assignment_id;
    }

    public void setVehicle_number(String vehicle_number) {
        this.vehicle_number = vehicle_number;
    }

    public void setVehicle_type(String vehicle_type) {
        this.vehicle_type = vehicle_type;
    }

    public void setDriver_name(String driver_name) {
        this.driver_name = driver_name;
    }

    public void setVehicle_status(String vehicle_status) {
        this.vehicle_status = vehicle_status;
    }
}
