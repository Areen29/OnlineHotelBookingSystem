package com.example.HotelSystem.repositories;

import java.util.List;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.HotelSystem.model.Admin;


@Repository
public interface AdminRepository extends CrudRepository<Admin, Long> {

    @Query("from Admin a where a.firstName like concat(concat('%', :firstName), '%')")
    public List<Admin> findByFirstName(@Param("firstName") String firstName);

    public List<Admin> findByFirstNameAndQualification(String firstName, String qualification);
}
