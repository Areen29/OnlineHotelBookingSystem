package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.example.HotelSystem.controller.CustomerController;
import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.service.CustomerService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

    @Mock
    CustomerService customerService;

    @InjectMocks
    CustomerController customerController;

    @Test
    void testFindAllCustomers() {
        Customer c1 = new Customer();
        Customer c2 = new Customer();
        when(customerService.findAll()).thenReturn(Arrays.asList(c1, c2));
        List<Customer> result = customerController.find();
        assertEquals(2, result.size());
    }

    @Test
    void testFindByFirstName() {
        Customer c = new Customer();
        c.setFirstName("Fatima");
        when(customerService.findByFirstName("Fatima")).thenReturn(Arrays.asList(c));
        List<Customer> result = customerController.find("Fatima");
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteCustomer() {
        customerController.delete(5L);
    }
}
