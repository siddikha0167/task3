package com.example.task3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task3.Model.ConferenceRoom;

public interface ConferenceRoomRepository
        extends JpaRepository<ConferenceRoom, Long> {

}