package com.example.test.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.test.Model.VehicleEntity;
import com.example.test.Service.VehicleService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public VehicleEntity additem(@RequestBody VehicleEntity item) {
        return service.add(item);
    }

    @GetMapping
    public List<VehicleEntity> getitems() {
        return service.getall();
    }

    @GetMapping("/{id}")
    public VehicleEntity getbyid(@PathVariable Long id) {
        return service.getid(id);
    }

    @PutMapping("/{id}")
    public VehicleEntity upditem(@PathVariable Long id,
                                 @RequestBody VehicleEntity item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public String deleteid(@PathVariable Long id) {
        try {
            service.delete(id);
            return "Deleted Successfully";
        } catch (Exception e) {
            return "Error !!!";
        }
    }
}
