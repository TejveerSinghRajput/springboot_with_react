package com.rdt.rdbms;

import com.rdt.nosql.NoSqlApplication;
import com.rdt.nosql.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

public class RdbmsApplication {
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
