package com.example.HotelSystem.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.HotelSystem.model.Room;

@Repository
public interface RoomRepository extends CrudRepository<Room, Long> {
    public List<Room> findByType(String type);
    public List<Room> findByAvailable(boolean available);
}
