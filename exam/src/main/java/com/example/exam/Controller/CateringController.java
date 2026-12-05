
package com.example.exam.Controller;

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

import com.example.exam.Model.CateringEntity;
import com.example.exam.Service.CateringService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/catering-packages")
public class CateringController {

    private final CateringService service;

    public CateringController(CateringService service) {
        this.service = service;
    }

    @PostMapping
    public CateringEntity additem(@RequestBody CateringEntity item) {
        return service.add1(item);
    }

    @GetMapping
    public List<CateringEntity> getitems() {
        return service.get();
    }

    @GetMapping("/{id}")
    public CateringEntity getbyid(@PathVariable Long id) {
        return service.id(id);
    }

    @PutMapping("/{id}")
    public CateringEntity upditem(@PathVariable Long id,
                                  @RequestBody CateringEntity item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public String deleteid(@PathVariable Long id) {
        try {
            service.del(id);
            return "Deleted Successfully";
        } catch (Exception e) {
            return "Error !!!";
        }
    }
}
