package com.rdt.nosql.service;

import com.rdt.nosql.entity.EmployeeEntity;
import com.rdt.nosql.repo.EmployeeRepo;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;

public class SeedDb {

    @Autowired
    private EmployeeRepo repo;

    @PostConstruct
    public void init(){
        repo.save(new EmployeeEntity(1,"Ram Ji","London",91000));
        repo.save(new EmployeeEntity(2,"Shyam Ji","India",82000));
        repo.save(new EmployeeEntity(3,"Shiv Ji","Kailash",73000));
        repo.save(new EmployeeEntity(4,"Bhrama Ji","America",94000));
        repo.save(new EmployeeEntity(5,"Ganesh Ji","Belfast",85000));
        repo.save(new EmployeeEntity(6,"Vivekananda Ji","Kailash",66000));
        repo.save(new EmployeeEntity(7,"Shubhash Ji","Kailash",97000));
        repo.save(new EmployeeEntity(8,"Kartik Ji","Kailash",55000));
        repo.save(new EmployeeEntity(9,"Tejveer Singh","India",10000));
        repo.save(new EmployeeEntity(10,"John Doe","USA",45000));
        repo.save(new EmployeeEntity(11,"Jane Smith","UK",52000));
        repo.save(new EmployeeEntity(12,"Alice Johnson","Canada",48000));
        repo.save(new EmployeeEntity(13,"Bob Brown","Australia",30000));
        repo.save(new EmployeeEntity(14,"Charlie Davis","Germany",60000));
        repo.save(new EmployeeEntity(15,"Eve Wilson","France",35000));
    }

//    @PreDestroy
//    public void cleanUp(){
//        repo.deleteAll();
//    }
}
