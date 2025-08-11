package com.example.HotelSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HotelSystem.model.Admin;
import com.example.HotelSystem.repositories.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public List<Admin> findAll() {
        return (List<Admin>) adminRepository.findAll();
    }

    public List<Admin> findByFirstName(String firstName) {
        return adminRepository.findByFirstName(firstName);
    }

    public List<Admin> findByFirstNameAndQualification(String firstName, String qualification) {
        return adminRepository.findByFirstNameAndQualification(firstName, qualification);
    }

    public void deleteById(Long id) {
        adminRepository.deleteById(id);
    }
}
