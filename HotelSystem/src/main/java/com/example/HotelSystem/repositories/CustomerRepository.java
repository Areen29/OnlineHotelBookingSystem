package com.example.HotelSystem.repositories;
import com.example.HotelSystem.model.Customer;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface CustomerRepository extends CrudRepository<Customer, Long> {

    @Query("from Customer c where c.firstName like concat(concat('%', :firstName), '%')")
    public List<Customer> findByFirstName(@Param("firstName") String name);

    @Query("from Customer c where c.firstName = ?1 and c.lastName = ?2")
    public List<Customer> findCustomerByFirstNameAndLastName(String firstName, String lastName);
}
