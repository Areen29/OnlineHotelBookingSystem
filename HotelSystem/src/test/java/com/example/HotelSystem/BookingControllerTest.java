package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.example.HotelSystem.controller.BookingController;
import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.BookingRepository;
import com.example.HotelSystem.repositories.CustomerRepository;
import com.example.HotelSystem.repositories.RoomRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class BookingControllerTest {

    @Mock
    BookingRepository bookingRepository;

    @Mock
    CustomerRepository customerRepository;

    @Mock
    RoomRepository roomRepository;

    @InjectMocks
    BookingController bookingController;

    @Test
    void testGetAllBookings() {
        Booking b1 = new Booking();
        Booking b2 = new Booking();
        when(bookingRepository.findAll()).thenReturn(Arrays.asList(b1, b2));
        List<Booking> result = bookingController.getAllBookings();
        assertEquals(2, result.size());
    }

    @Test
    void testGetBookingsByCustomer() {
        Customer c = new Customer();
        c.setCustomerId(1L);
        Booking b = new Booking();
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));
        when(bookingRepository.findByCustomer(c)).thenReturn(Arrays.asList(b));
        List<Booking> result = bookingController.getBookingsByCustomer(1L);
        assertEquals(1, result.size());
    }

    @Test
    void testGetBookingsByRoom() {
        Room r = new Room();
        r.setRoomId(2L);
        Booking b = new Booking();
        when(roomRepository.findById(2L)).thenReturn(Optional.of(r));
        when(bookingRepository.findByRoom(r)).thenReturn(Arrays.asList(b));
        List<Booking> result = bookingController.getBookingsByRoom(2L);
        assertEquals(1, result.size());
    }

    @Test
    void testCreateBooking() {
        Booking b = new Booking();
        b.setBookingId(100L);
        when(bookingRepository.save(any(Booking.class))).thenReturn(b);

        String result = bookingController.createBooking(b);

        assertEquals("Booking created successfully", result);
    }


    @Test
    void testDeleteBooking() {
        bookingController.deleteBooking(10L);
    }
}
