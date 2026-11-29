package com.example.modelClass;

import java.util.Objects;

public class ProductionTask {
    private String taskId;
    private String taskType;
    private String assignedTeam;
    private String deadline;

    public ProductionTask(String taskId, String taskType, String assignedTeam, String deadline) {
        this.taskId = taskId;
        this.taskType = taskType;
        this.assignedTeam = assignedTeam;
        this.deadline = deadline;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getTaskType() {
        return taskType;
    }

    public String getAssignedTeam() {
        return assignedTeam;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public void setAssignedTeam(String assignedTeam) {
        this.assignedTeam = assignedTeam;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return "ProductionTask{" +
                "taskId='" + taskId + '\'' +
                ", taskType='" + taskType + '\'' +
                ", assignedTeam='" + assignedTeam + '\'' +
                ", deadline='" + deadline + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(o==null || getClass()!= o.getClass()) return false;
        ProductionTask that = (ProductionTask) o;
        return java.util.Objects.equals(taskId,that.taskId);

    }
    @Override
    public int hashCode(){
        return Objects.hash(taskId);
    }
}
