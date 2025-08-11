package com.example.HotelSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.RoomRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoomService {

    final RoomRepository roomRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> findAll() {
        return (List<Room>) roomRepository.findAll();
    }

    public List<Room> findByType(String type) {
        return roomRepository.findByType(type);
    }

    public List<Room> findByAvailability(boolean status) {
        return roomRepository.findByAvailable(status);
    }
    @Transactional
    public void deleteById(Long id) {
        roomRepository.deleteById(id);
    }
}
