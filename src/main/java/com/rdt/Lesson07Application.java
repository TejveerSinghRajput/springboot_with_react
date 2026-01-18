package com.rdt;

import com.rdt.rdbms.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class Lesson07Application {
	private static Logger log = LoggerFactory.getLogger(Lesson07Application.class);

	public static void main(String[] args) {
		try {
			ApplicationContext context = SpringApplication.run(Lesson07Application.class, args);
			EmployeeService service = context.getBean(EmployeeService.class);
			service.useStandardRepoMethods();
			service.UseCustomerQueryMethods();
		} catch (Exception e){
			log.error("Exception in Lesson07Application: " + e.getMessage());
		}
	}

}
