package com.example.HotelSystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import com.example.HotelSystem.model.Admin;
import com.example.HotelSystem.repositories.AdminRepository;
import com.example.HotelSystem.service.AdminService;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    AdminRepository adminRepository;

    @InjectMocks
    AdminService adminService;

    @Test
    void testFindAllAdmins() {
        Admin admin1 = new Admin();
        admin1.setAdminId(1L);
        admin1.setFirstName("Fatima");

        Admin admin2 = new Admin();
        admin2.setAdminId(2L);
        admin2.setFirstName("Hasan");

        when(adminRepository.findAll()).thenReturn(Arrays.asList(admin1, admin2));

        List<Admin> result = adminService.findAll();
        assertEquals(2, result.size());
        assertEquals("Fatima", result.get(0).getFirstName());
    }
}
