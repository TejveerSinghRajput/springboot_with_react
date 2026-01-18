package com.rdt.nosql.service;

import com.rdt.nosql.entity.EmployeeEntity;
import com.rdt.nosql.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public void useStandardRepoMethods() {
        // Insert an employee
         EmployeeEntity newEmp = new EmployeeEntity(-1, "Tejveer Singh", "Indian", 10000);
         newEmp = employeeRepo.save(newEmp);
         System.out.printf("Inserted employee , id %d\n", newEmp.getEmployeeId());

        // Get count of all employees.
        System.out.printf("There are now %d employees \n", employeeRepo.count());

        // Get all employees.
         displayEmployees("All employees: ", employeeRepo.findAll());
    }

    private void displayEmployees(String s, List<EmployeeEntity> all) {
    }

    public void useCustomQueryMethods(){
        // Get employees by region
         displayEmployees("All Employees in Kailash region: ", employeeRepo.findByRegion("Kailash"));

        // Get employees in a salary range
         displayEmployees("Employees with salary between 25000 and 60000: ",
                 employeeRepo.findInSalaryRange(25000,60000));

         // Get a page of employees.
        Pageable pageable = PageRequest.of(0,2, Sort.Direction.DESC,"Ram Ji");
        Page<EmployeeEntity> page = employeeRepo.findByDoshGreaterThan(25000, pageable);
         displayEmployees("Employees with salary greater than 25000 (page number: ", page.getContent(),page.getNumber(), page.getTotalPages());
    }

    private void displayEmployees(String message, Iterable<EmployeeEntity> employees, int number, int totalPages) {
        System.out.printf("\n%s between %s and %s)\n", message, number, totalPages);
        for(EmployeeEntity emp: employees){
            System.out.println(emp);
        }
    }
}
