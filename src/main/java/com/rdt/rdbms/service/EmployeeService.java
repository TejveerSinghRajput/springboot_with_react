package com.rdt.rdbms.service;

import com.rdt.rdbms.entity.EmployeeEntity;
import com.rdt.rdbms.repo.EmployeeRepo;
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
        EmployeeEntity newEmp = new EmployeeEntity(-1, "Tejveer Singh", 10000, "Indian");
        newEmp = employeeRepo.save(newEmp);
        System.out.printf("Inserted employee , id %d\n", newEmp.getEmployeeId());

        // Get count of all employees.
        System.out.printf("There are now %d employees \n", employeeRepo.count());

        // Get all employees.
        displayEmployees("All employees: ", employeeRepo.findAll());
    }

    public void UseCustomerQueryMethods(){
    // Get employees by region
        displayEmployees("All Employees in Kailash region: ", employeeRepo.findByRegion("Kailash"));

        // Get employees in a salary range
        displayEmployees("Employees with salary between 25000 and 60000: ",
                employeeRepo.findInSalaryRange(25000,60000));

        // Get employees with salary greater than a value, with pagination
        Pageable pageable = PageRequest.of(0,2, Sort.Direction.DESC, "dosh");
        Page<EmployeeEntity> page = employeeRepo.findByDoshGreaterThan(25000, pageable);
        displayEmployees("Employees with salary greater than 25000 (page number: ", page.getContent(),page.getNumber(), page.getTotalPages());
    }

    private void displayEmployees(String message, List<EmployeeEntity> employees, int number, int totalPages) {
        System.out.printf("\n%s between %s and %s)\n", message, number, totalPages);
        for(EmployeeEntity emp: employees){
            System.out.println(emp);
        }
    }

    private void displayEmployees(String message, Iterable<EmployeeEntity> employees){
        System.out.printf("\n%s\n", message);
        for(EmployeeEntity emp: employees){
            System.out.println(emp);
        }
    }
}
