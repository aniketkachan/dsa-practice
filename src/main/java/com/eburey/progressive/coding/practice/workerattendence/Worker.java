package com.eburey.progressive.coding.practice.workerattendence;

public class Worker {

    String workerId;
    String position;
    int compensation;
    Integer timestamp;
    Integer totalTime;

    public Worker(String workerId, String position, int compensation) {
        this.workerId = workerId;
        this.position = position;
        this.compensation = compensation;
    }
    public Worker(String workerId, String position, int compensation, int timestamp, int totalTime) {
        this.workerId = workerId;
        this.position = position;
        this.compensation = compensation;
        this.timestamp = timestamp;
        this.totalTime = totalTime;
    }

    public String getWorkerId() {
        return workerId;
    }

    public void setWorkerId(String workerId) {
        this.workerId = workerId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getCompensation() {
        return compensation;
    }

    public void setCompensation(int compensation) {
        this.compensation = compensation;
    }

    public Integer getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Integer timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Integer totalTime) {
        this.totalTime = totalTime;
    }
}
