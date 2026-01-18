package com.rdt.rdbms.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class SeedDb {

    @Autowired
    private JdbcTemplate template;

    @PostConstruct
    public void init() {
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Ram Ji", 21000, "London");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Shyam Ji", 22000, "India");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Shiv Ji", 23000, "Kailash");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Bhrama Ji", 24000, "America");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Ganesh Ji", 25000, "Belfast");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Vivekananda Ji", 26000, "Kailash");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Shubhash Ji", 27000, "Kailash");
        template.update("insert into Employees(name, salary, region) values(?,?,?)", "Kartik Ji", 55000, "Kailash");
    }
}