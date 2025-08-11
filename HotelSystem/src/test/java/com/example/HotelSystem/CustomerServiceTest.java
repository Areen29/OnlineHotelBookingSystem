package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.repositories.CustomerRepository;
import com.example.HotelSystem.service.CustomerService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    CustomerRepository customerRepository;

    @InjectMocks
    CustomerService customerService;

    @Test
    void testFindAll() {
        Customer c1 = new Customer();
        Customer c2 = new Customer();
        when(customerRepository.findAll()).thenReturn(Arrays.asList(c1, c2));
        List<Customer> result = customerService.findAll();
        assertEquals(2, result.size());
    }

    @Test
    void testFindByFirstName() {
        Customer c = new Customer();
        c.setFirstName("Fatima");
        when(customerRepository.findByFirstName("Fatima")).thenReturn(Arrays.asList(c));
        List<Customer> result = customerService.findByFirstName("Fatima");
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteById() {
        customerService.deleteById(1L);
        verify(customerRepository).deleteById(1L);
    }
}
