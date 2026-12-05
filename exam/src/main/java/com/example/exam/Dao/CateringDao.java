
package com.example.exam.Dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.exam.Model.CateringEntity;
import com.example.exam.Repository.CateringRepository;

@Component
public class CateringDao {

    private final CateringRepository repository;

    public CateringDao(CateringRepository repository) {
        this.repository = repository;
    }

    public CateringEntity add(CateringEntity item) {
        return repository.save(item);
    }

    public List<CateringEntity> getal() {
        return repository.findAll();
    }

    public CateringEntity getid(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delid(Long id) {
        repository.deleteById(id);
    }

    public CateringEntity upEmp(Long id, CateringEntity item) {

        CateringEntity old = repository.findById(id).orElseThrow();

        old.setPackagename(item.getPackagename());
        old.setFoodcategory(item.getFoodcategory());
        old.setMealtype(item.getMealtype());
        old.setPriceperperson(item.getPriceperperson());
        old.setMinimumguests(item.getMinimumguests());
        old.setMaximumguests(item.getMaximumguests());
        old.setPackagedescription(item.getPackagedescription());

        return repository.save(old);
    }
}
