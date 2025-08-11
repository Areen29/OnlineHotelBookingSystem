package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.example.HotelSystem.model.Admin;
import com.example.HotelSystem.repositories.AdminRepository;
import com.example.HotelSystem.service.AdminService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ServiceAdminTest {

    @Mock
    AdminRepository adminRepository;

    @InjectMocks
    AdminService adminService;

    @Test
    void testFindAll() {
        Admin a1 = new Admin();
        Admin a2 = new Admin();
        when(adminRepository.findAll()).thenReturn(Arrays.asList(a1, a2));
        List<Admin> result = adminService.findAll();
        assertEquals(2, result.size());
    }

    @Test
    void testFindByFirstName() {
        Admin a = new Admin();
        a.setFirstName("Hasan");
        when(adminRepository.findByFirstName("Hasan")).thenReturn(Arrays.asList(a));
        List<Admin> result = adminService.findByFirstName("Hasan");
        assertEquals(1, result.size());
    }

    @Test
    void testFindByFirstNameAndQualification() {
        Admin a = new Admin();
        a.setFirstName("Hasan");
        a.setQualification("MBA");
        when(adminRepository.findByFirstNameAndQualification("Hasan", "MBA")).thenReturn(Arrays.asList(a));
        List<Admin> result = adminService.findByFirstNameAndQualification("Hasan", "MBA");
        assertEquals(1, result.size());
    }

    @Test
    void testDeleteById() {
        adminService.deleteById(1L);
        verify(adminRepository).deleteById(1L);
    }
}
