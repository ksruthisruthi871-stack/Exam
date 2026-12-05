package com.example.test.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.test.Dao.VehicleDao;
import com.example.test.Model.VehicleEntity;

@Service
public class VehicleService {

    private final VehicleDao dao;

    public VehicleService(VehicleDao dao) {
        this.dao = dao;
    }

    public VehicleEntity add(VehicleEntity item) {
        return dao.add(item);
    }

    public List<VehicleEntity> getall() {
        return dao.getall();
    }

    public VehicleEntity getid(Long id) {
        return dao.getid(id);
    }

    public VehicleEntity update(Long id, VehicleEntity item) {
        return dao.update(id, item);
    }

    public void delete(Long id) {
        dao.delete(id);
    }
}