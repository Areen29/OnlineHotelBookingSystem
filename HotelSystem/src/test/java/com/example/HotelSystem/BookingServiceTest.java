package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.BookingRepository;
import com.example.HotelSystem.repositories.CustomerRepository;
import com.example.HotelSystem.repositories.RoomRepository;
import com.example.HotelSystem.service.BookingService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    BookingRepository bookingRepository;

    @Mock
    RoomRepository roomRepository;

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    BookingService bookingService;

    @Test
    void testFindAll() {
        Booking b1 = new Booking();
        Booking b2 = new Booking();
        when(bookingRepository.findAll()).thenReturn(Arrays.asList(b1, b2));
        List<Booking> result = bookingService.findAll();
        assertEquals(2, result.size());
    }

    @Test
    void testFindByCustomer() {
        Customer c = new Customer();
        c.setCustomerId(1L);
        Booking b = new Booking();
        when(customerRepository.findById(1L)).thenReturn(java.util.Optional.of(c));
        when(bookingRepository.findByCustomer(c)).thenReturn(Arrays.asList(b));
        List<Booking> result = bookingService.findByCustomer(1L);
        assertEquals(1, result.size());
    }

    @Test
    void testFindByRoom() {
        Room r = new Room();
        r.setRoomId(2L);
        Booking b = new Booking();
        when(roomRepository.findById(2L)).thenReturn(java.util.Optional.of(r));
        when(bookingRepository.findByRoom(r)).thenReturn(Arrays.asList(b));
        List<Booking> result = bookingService.findByRoom(2L);
        assertEquals(1, result.size());
    }

    @Test
    void testCreateBooking_Success() {
        Customer c = new Customer();
        c.setAccountBalance(50000);
        Room r = new Room();
        r.setAvailable(true);
        r.setPricePerNight(3000);
        r.setDiscount(10);
        LocalDate in = LocalDate.of(2025, 7, 25);
        LocalDate out = LocalDate.of(2025, 7, 28);

        when(customerRepository.findById(1L)).thenReturn(java.util.Optional.of(c));
        when(roomRepository.findById(1L)).thenReturn(java.util.Optional.of(r));
        when(bookingRepository.findByRoomAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(r, out, in)).thenReturn(Collections.emptyList());

        Booking b = new Booking();
        when(bookingRepository.save(org.mockito.Mockito.any())).thenReturn(b);

        Booking result = bookingService.createBooking(1L, 1L, in, out, "account");
        assertEquals(b, result);
    }

    @Test
    void testCreateBooking_RoomNotAvailable() {
        Customer c = new Customer();
        Room r = new Room();
        r.setAvailable(false);

        when(customerRepository.findById(1L)).thenReturn(java.util.Optional.of(c));
        when(roomRepository.findById(1L)).thenReturn(java.util.Optional.of(r));

        Booking result = bookingService.createBooking(1L, 1L, LocalDate.now(), LocalDate.now().plusDays(2), "account");
        assertNull(result);
    }

    @Test
    void testDeleteById() {
        bookingService.deleteById(1L);
    }
}
