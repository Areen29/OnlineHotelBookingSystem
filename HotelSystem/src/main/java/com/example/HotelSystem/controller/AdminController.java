package com.example.HotelSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.HotelSystem.model.Admin;
import com.example.HotelSystem.service.AdminService;

@RestController
@RequestMapping("admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @GetMapping("find")
    public List<Admin> find() {
        return adminService.findAll();
    }

    @GetMapping("find/{firstName}")
    public List<Admin> find(@PathVariable("firstName") String firstName) {
        return adminService.findByFirstName(firstName);
    }

    @GetMapping("find/{firstName}/{qualification}")
    public List<Admin> find(@PathVariable("firstName") String firstName, @PathVariable("qualification") String qualification) {
        return adminService.findByFirstNameAndQualification(firstName, qualification);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        adminService.deleteById(id);
    }
}
