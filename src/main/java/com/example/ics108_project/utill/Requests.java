package com.example.ics108_project.utill;

import java.time.LocalDateTime;
import java.util.HashMap;

public class Requests {
    private String user;
    private String roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    public Requests(String user,String roomId, LocalDateTime startTime, LocalDateTime endTime) {
        this.user = user;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = "Pending";
    }

    // Getters and setters
    public String getUser() { return user; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getRoomId() { return roomId; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void accept(){
        this.status = "Accepted";
    }

    public void reject(){
        this.status = "Rejected";
    }

    @Override
    public String toString() {
        return  user + " | "+ roomId +" | " + startTime + " | " + endTime + " | " + status;
    }
}