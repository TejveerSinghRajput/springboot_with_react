package com.rdt.nosql.entity;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Field;

public class EmployeeEntity {

    @Id
    private long employeeId = -1;

    private String name;
    private String region;

    @Field("salary" )
    private double dosh;

    public EmployeeEntity(long employeeId, String name, String region, double dosh) {
        this.employeeId = employeeId;
        this.name = name;
        this.region = region;
        this.dosh = dosh;
    }

    public long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(long employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getDosh() {
        return dosh;
    }

    public void setDosh(double dosh) {
        this.dosh = dosh;
    }

    @Override
    public String toString() {
        return "EmployeeEntity{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", region='" + region + '\'' +
                ", dosh=" + dosh +
                '}';
    }
}
