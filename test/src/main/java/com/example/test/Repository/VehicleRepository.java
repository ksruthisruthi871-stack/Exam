package com.example.test.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test.Model.VehicleEntity;

public interface VehicleRepository extends JpaRepository<VehicleEntity, Long> {

}
