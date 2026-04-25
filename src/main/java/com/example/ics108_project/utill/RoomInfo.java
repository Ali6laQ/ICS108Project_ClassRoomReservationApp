package com.example.ics108_project.utill;


import java.time.LocalDate;
import java.time.LocalDateTime;

//This whole class represents a room's details, including its capacity, start time, end time, and reservation status with getters and setters.
public class RoomInfo {
     String capacity;
     LocalDateTime startTime;
     LocalDateTime endTime;
     boolean reservedState;

    public RoomInfo(String capacity, LocalDateTime startTime, LocalDateTime endDate) {
        this.capacity = capacity;
        this.startTime = startTime;
        this.endTime = endDate;
        this.reservedState = false; //assuming it is not reserved at the start
    }

    public RoomInfo(String capacity, LocalDateTime startTime, LocalDateTime endTime, boolean reservedState){
        this( capacity, startTime, endTime);
        this.reservedState = reservedState;
    }

    public String getCapacity() {
        return capacity;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public boolean getReservedState() {
        return reservedState;
    }
    public void setReservedState(boolean reservedState){
        this.reservedState = reservedState;
    }

    @Override
    public String toString() {
        return "Capacity: " + capacity + " | Start: " + startTime + " | End: " + endTime + " | Reserved: " + reservedState;
    }
}
