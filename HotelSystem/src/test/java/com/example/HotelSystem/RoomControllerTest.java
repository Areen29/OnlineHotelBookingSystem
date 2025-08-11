package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.example.HotelSystem.controller.RoomController;
import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.RoomRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoomControllerTest {

    @Mock
    RoomRepository roomRepository;

    @InjectMocks
    RoomController roomController;

    @Test
    void testFindAllRooms() {
        Room r1 = new Room();
        Room r2 = new Room();
        when(roomRepository.findAll()).thenReturn(Arrays.asList(r1, r2));
        List<Room> result = roomController.find();
        assertEquals(2, result.size());
    }

    @Test
    void testFindByType() {
        Room r = new Room();
        r.setType("Suite");
        when(roomRepository.findByType("Suite")).thenReturn(Arrays.asList(r));
        List<Room> result = roomController.findByType("Suite");
        assertEquals(1, result.size());
    }

    @Test
    void testFindByAvailability() {
        Room r = new Room();
        r.setAvailable(true);
        when(roomRepository.findByAvailable(true)).thenReturn(Arrays.asList(r));
        List<Room> result = roomController.findByAvailability(true);
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteRoom() {
        roomController.delete(3L);
    }
}
