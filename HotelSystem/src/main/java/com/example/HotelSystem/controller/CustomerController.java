package com.example.HotelSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.HotelSystem.model.Customer;
import com.example.HotelSystem.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/find")
    public List<Customer> find() {
        return customerService.findAll();
    }

    @GetMapping("/find/{name}")
    public List<Customer> find(@PathVariable("name") String name) {
        return customerService.findByFirstName(name);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        customerService.deleteById(id);
    }
}
