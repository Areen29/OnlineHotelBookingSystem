package com.example.HotelSystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.model.Room;
import com.example.HotelSystem.repositories.BookingRepository;
import com.example.HotelSystem.repositories.CustomerRepository;
import com.example.HotelSystem.repositories.RoomRepository;

@Service
public class BookingService {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    RoomRepository roomRepository;

    @Autowired
    CustomerRepository customerRepository;

    public List<Booking> findAll() {
        return (List<Booking>) bookingRepository.findAll();
    }

    public List<Booking> findByCustomer(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        return bookingRepository.findByCustomer(customer);
    }

    public List<Booking> findByRoom(Long roomId) {
        Room room = roomRepository.findById(roomId).orElse(null);
        return bookingRepository.findByRoom(room);
    }

    @Transactional
    public Booking createBooking(Long customerId, Long roomId, LocalDate checkIn, LocalDate checkOut, String paymentMethod) {
        Room room = roomRepository.findById(roomId).orElse(null);
        Customer customer = customerRepository.findById(customerId).orElse(null);

        if (room == null || customer == null || !room.isAvailable()) {
            return null;
        }

        List<Booking> existing = bookingRepository.findByRoomAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(
                room, checkOut, checkIn);

        if (!existing.isEmpty()) {
            return null;
        }

        double discount = room.getDiscount();
        double pricePerNight = room.getPricePerNight();
        long days = checkOut.toEpochDay() - checkIn.toEpochDay();
        double total = days * pricePerNight * (1 - (discount / 100.0));

        if (paymentMethod.equalsIgnoreCase("account") && customer.getAccountBalance() < total) {
            return null;
        }

        if (paymentMethod.equalsIgnoreCase("account")) {
            customer.setAccountBalance(customer.getAccountBalance() - total);
            customerRepository.save(customer);
        }

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setRoom(room);
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setTotalPrice(total);
        booking.setPaymentMethod(paymentMethod);

        return bookingRepository.save(booking);
    }

    public void deleteById(Long id) {
        bookingRepository.deleteById(id);
    }
}
