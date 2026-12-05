package com.example.task3.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ConferenceRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;

    @Column(length = 100)
    private String roomName;

    @Column(unique = true, length = 100)
    private String roomNumber;

    @Column(length = 100)
    private String buildingName;

    private Integer floorNumber;

    private Integer seatingCapacity;

    @Column(length = 255)
    private String equipmentAvailable;

    private Double hourlyCharge;

    private String roomStatus;

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public Integer getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(Integer floorNumber) {
        this.floorNumber = floorNumber;
    }

    public Integer getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(Integer seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public String getEquipmentAvailable() {
        return equipmentAvailable;
    }

    public void setEquipmentAvailable(String equipmentAvailable) {
        this.equipmentAvailable = equipmentAvailable;
    }

    public Double getHourlyCharge() {
        return hourlyCharge;
    }

    public void setHourlyCharge(Double hourlyCharge) {
        this.hourlyCharge = hourlyCharge;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }
}