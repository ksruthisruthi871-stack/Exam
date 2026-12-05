package com.example.exam.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.exam.Dao.CateringDao;
import com.example.exam.Model.CateringEntity;



@Service 
public class CateringService {
  
    private final CateringDao dao;

    public CateringService(CateringDao dao)
    {
        this.dao=dao;
    }

    public CateringEntity add1(CateringEntity item)
    {
        return dao.add(item);
    }

    public List<CateringEntity> get()
    {
        return dao.getal();
    }

    public CateringEntity id(Long id)
    {
        return  dao.getid(id);
    }

    public void del(Long id)
    {
        dao.delid(id);
    }

    public CateringEntity update(Long id , CateringEntity item)
    {
        return dao.upEmp(id, item);
    }
}
