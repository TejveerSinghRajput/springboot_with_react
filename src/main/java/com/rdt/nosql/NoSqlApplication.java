package com.rdt.nosql;

import com.rdt.nosql.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class NoSqlApplication {

    public static void main(String[] args) {
        try {
            ApplicationContext applicationContext = SpringApplication.run(NoSqlApplication.class, args);
            EmployeeService service = applicationContext.getBean(EmployeeService.class);
            service.useStandardRepoMethods();
            service.useCustomQueryMethods();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
