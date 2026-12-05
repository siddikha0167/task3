package com.example.task3.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task3.DAO.ConferenceRoomDAO;
import com.example.task3.Model.ConferenceRoom;

@Service
public class ConferenceRoomService {

    public final ConferenceRoomDAO dao;

    public ConferenceRoomService(ConferenceRoomDAO dao) {
        this.dao = dao;
    }

    // Save room
    public ConferenceRoom saveRoom(ConferenceRoom room) {
        return dao.saveRoom(room);
    }

    // Get all rooms
    public List<ConferenceRoom> getRooms() {
        return dao.getRooms();
    }

    // Get room by ID
    public ConferenceRoom getRoomById(Long id) {
        return dao.getRoomById(id);
    }

    // Delete room
    public void deleteRoom(Long id) {
        dao.deleteRoom(id);
    }

    // Update room
    public ConferenceRoom updateRoom(Long id, ConferenceRoom room) {
        return dao.updateRoom(id, room);
    }
}