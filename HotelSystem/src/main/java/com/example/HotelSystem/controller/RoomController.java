package com.example.HotelSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.repositories.RoomRepository;
import com.example.HotelSystem.repositories.BookingRepository;

@RestController
@RequestMapping("room")
public class RoomController {

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    BookingRepository bookingRepository;

    @GetMapping("find")
    public List<Room> find() {
        return (List<Room>) roomRepository.findAll();
    }

    @GetMapping("find/type/{type}")
    public List<Room> findByType(@PathVariable("type") String type) {
        return (List<Room>) roomRepository.findByType(type);
    }

    @GetMapping("find/available/{status}")
    public List<Room> findByAvailability(@PathVariable("status") boolean status) {
        return (List<Room>) roomRepository.findByAvailable(status);
    }

    @PostMapping("/create")
    public Room create(@RequestBody Room room) {
        return roomRepository.save(room);
    }

    @PutMapping("/update/{id}")
    public Room update(@PathVariable Long id, @RequestBody Room updatedRoom) {
        Room room = roomRepository.findById(id).orElseThrow();
        room.setType(updatedRoom.getType());
        room.setAvailable(updatedRoom.isAvailable());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        return roomRepository.save(room);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        Room room = roomRepository.findById(id).orElse(null);
        if (room == null) {
            return "Room not found!";
        }

       
        List<Booking> bookings = bookingRepository.findByRoom(room);
        bookingRepository.deleteAll(bookings);

        
        roomRepository.deleteById(id);
        return "Room deleted successfully!";
    }
}
