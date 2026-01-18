package com.rdt.rdbms.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Employees")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long employeeId = -1;
    private String name;
    private String region;

    @Column(name="salary")
    private double dosh;

    public EmployeeEntity(){

    }
    public EmployeeEntity(long employeeId, String name, double dosh,String region) {
        this.employeeId = employeeId;
        this.name = name;
        this.dosh = dosh;
        this.region = region;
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
