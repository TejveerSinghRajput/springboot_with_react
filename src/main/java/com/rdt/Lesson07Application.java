package com.rdt;

import com.rdt.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Lesson07Application {

	public static void main(String[] args) {
		try {
			ApplicationContext context = SpringApplication.run(Lesson07Application.class, args);
			EmployeeService service = context.getBean(EmployeeService.class);
			service.useStandardRepoMethods();
			service.UseCustomerQueryMethods();
		} catch (Exception e){
			e.printStackTrace();
		}
	}

}
