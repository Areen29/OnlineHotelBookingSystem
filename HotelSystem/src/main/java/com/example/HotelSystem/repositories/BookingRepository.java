package com.example.HotelSystem.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.HotelSystem.model.Booking;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.model.Room;

@Repository
public interface BookingRepository extends CrudRepository<Booking, Long> {
    List<Booking> findByCustomer(Customer customer);
    List<Booking> findByRoom(Room room);
    List<Booking> findByRoomAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(
        Room room, LocalDate checkOutDate, LocalDate checkInDate);

    @Query("SELECT b.room FROM Booking b WHERE b.checkInDate <= :checkOutDate AND b.checkOutDate >= :checkInDate")
    List<Room> findBookedRoomsBetweenDates(@Param("checkInDate") LocalDate checkInDate, @Param("checkOutDate") LocalDate checkOutDate);
}
