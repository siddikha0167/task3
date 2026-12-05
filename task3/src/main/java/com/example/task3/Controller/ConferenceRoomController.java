package com.example.task3.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.example.task3.Model.ConferenceRoom;
import com.example.task3.Service.ConferenceRoomService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/conference-rooms")
public class ConferenceRoomController {

    public final ConferenceRoomService service;

    public ConferenceRoomController(ConferenceRoomService service) {
        this.service = service;
    }

    // POST - Save conference room
    @PostMapping
    public ConferenceRoom saveRoom(@RequestBody ConferenceRoom room) {
        return service.saveRoom(room);
    }

    // GET - Get all conference rooms
    @GetMapping
    public List<ConferenceRoom> getRooms() {
        return service.getRooms();
    }

    // GET - Get conference room by ID
    @GetMapping("/{id}")
    public ConferenceRoom getRoomById(@PathVariable Long id) {
        return service.getRoomById(id);
    }

    // PUT - Update conference room
    @PutMapping("/{id}")
    public ConferenceRoom updateRoom(
            @PathVariable Long id,
            @RequestBody ConferenceRoom room) {

        return service.updateRoom(id, room);
    }

    // DELETE - Delete conference room
    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id) {
        service.deleteRoom(id);
    }
}