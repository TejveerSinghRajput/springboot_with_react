package com.rdt.nosql.repo;

import com.rdt.nosql.entity.EmployeeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface EmployeeRepo extends MongoRepository<EmployeeEntity, Long> {


    List<EmployeeEntity> findByRegion(String kailash);

    @Query("{ 'dosh' : { $gte: ?0, $lte: ?1 } }")
    List<EmployeeEntity> findInSalaryRange(int from, int to);

    Page<EmployeeEntity> findByDoshGreaterThan(double salary, Pageable pageable);
}
