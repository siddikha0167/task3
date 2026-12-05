package com.example.task3.DAO;


import java.util.List;

import org.springframework.stereotype.Component;

import com.example.task3.Model.ConferenceRoom;
import com.example.task3.Repository.ConferenceRoomRepository;

@Component
public class ConferenceRoomDAO {

    public final ConferenceRoomRepository repository;

    public ConferenceRoomDAO(ConferenceRoomRepository repository) {
        this.repository = repository;
    }

    // Save conference room
    public ConferenceRoom saveRoom(ConferenceRoom room) {
        return repository.save(room);
    }

    // Get all conference rooms
    public List<ConferenceRoom> getRooms() {
        return repository.findAll();
    }

    // Get conference room by ID
    public ConferenceRoom getRoomById(Long id) {
        return repository.findById(id).get();
    }

    // Delete conference room
    public void deleteRoom(Long id) {
        repository.deleteById(id);
    }

    // Update conference room
    public ConferenceRoom updateRoom(Long id, ConferenceRoom room) {

        ConferenceRoom oldData = repository.findById(id).orElseThrow();

        oldData.setRoomName(room.getRoomName());
        oldData.setRoomNumber(room.getRoomNumber());
        oldData.setBuildingName(room.getBuildingName());
        oldData.setFloorNumber(room.getFloorNumber());
        oldData.setSeatingCapacity(room.getSeatingCapacity());
        oldData.setEquipmentAvailable(room.getEquipmentAvailable());
        oldData.setHourlyCharge(room.getHourlyCharge());
        oldData.setRoomStatus(room.getRoomStatus());

        return repository.save(oldData);
    }
}