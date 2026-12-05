package com.example.test.Dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.test.Model.VehicleEntity;
import com.example.test.Repository.VehicleRepository;

@Component
public class VehicleDao {

    private final VehicleRepository repository;

    public VehicleDao(VehicleRepository repository) {
        this.repository = repository;
    }

    public VehicleEntity add(VehicleEntity item) {
        return repository.save(item);
    }

    public List<VehicleEntity> getall() {
        return repository.findAll();
    }

    public VehicleEntity getid(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public VehicleEntity update(Long id, VehicleEntity item) {

        VehicleEntity old = repository.findById(id).orElseThrow();

        old.setBrand(item.getBrand());
        old.setModel(item.getModel());
        old.setRegistrationNumber(item.getRegistrationNumber());
        old.setVehicleType(item.getVehicleType());
        old.setPrice(item.getPrice());
        old.setManufacturingYear(item.getManufacturingYear());

        return repository.save(old);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}