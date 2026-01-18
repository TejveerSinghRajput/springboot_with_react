package com.rdt.rdbms.repo;

import com.rdt.rdbms.entity.EmployeeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface EmployeeRepo extends CrudRepository<EmployeeEntity, Long> {

    List<EmployeeEntity> findByRegion(String region);

    @Query("select emp from EmployeeEntity emp where emp.dosh >=?1 and emp.dosh <=?2")
    List<EmployeeEntity> findInSalaryRange(double from,double to);

    Page<EmployeeEntity> findByDoshGreaterThan(double salary, Pageable pageable);
}
