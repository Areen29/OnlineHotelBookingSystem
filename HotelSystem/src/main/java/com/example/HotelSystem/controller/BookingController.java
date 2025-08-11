package com.example.HotelSystem.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.BookingRepository;
import com.example.HotelSystem.repositories.CustomerRepository;
import com.example.HotelSystem.repositories.RoomRepository;

@RestController
@RequestMapping("booking")
public class BookingController {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    CustomerRepository customerRepository;

    @GetMapping("all")
    public List<Booking> getAllBookings() {
        return (List<Booking>) bookingRepository.findAll();
    }

    @GetMapping("customer/{id}")
    public List<Booking> getBookingsByCustomer(@PathVariable("id") Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        return bookingRepository.findByCustomer(customer);
    }

    @GetMapping("room/{id}")
    public List<Booking> getBookingsByRoom(@PathVariable("id") Long roomId) {
        Room room = roomRepository.findById(roomId).orElse(null);
        return bookingRepository.findByRoom(room);
    }

    @PostMapping("create")
    public String createBooking(@RequestBody Booking booking) {
        
        Customer customer = customerRepository.findById(booking.getCustomer().getCustomerId()).orElse(null);
        Room room = roomRepository.findById(booking.getRoom().getRoomId()).orElse(null);

        if (customer == null || room == null) {
            return "Booking failed: Customer or Room not found.";
        }

        double discount = room.getDiscount();
        double pricePerNight = room.getPricePerNight();
        long days = booking.getCheckOutDate().toEpochDay() - booking.getCheckInDate().toEpochDay();
        double total = days * pricePerNight * (1 - (discount / 100.0));

        if (customer.getAccountBalance() < total) {
            return "Booking failed: Insufficient funds.";
        }

        customer.setAccountBalance(customer.getAccountBalance() - total);
        customerRepository.save(customer);

        booking.setTotalPrice(total);
        booking.setPaymentMethod(booking.getPaymentMethod());
        bookingRepository.save(booking);

        return "Booking successful!";
    }


    @DeleteMapping("delete/{id}")
    public void deleteBooking(@PathVariable("id") Long id) {
        bookingRepository.deleteById(id);
    }

    @GetMapping("available")
    public List<Room> getAvailableRooms(@RequestParam String checkIn, @RequestParam String checkOut) {
        LocalDate checkInDate = LocalDate.parse(checkIn);
        LocalDate checkOutDate = LocalDate.parse(checkOut);

        List<Room> allRooms = (List<Room>) roomRepository.findAll();
        List<Room> bookedRooms = bookingRepository.findBookedRoomsBetweenDates(checkInDate, checkOutDate);

        allRooms.removeAll(bookedRooms);
        return allRooms;
    }
}