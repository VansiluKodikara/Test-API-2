package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
public class TestAPI {

    @GetMapping
    public String getIntro(){
        return "Welcome to Test-API-2 by Vansilu Kodikara. USER GUIDE - type any of these directions to direct you to the data. DIRECTIONS - ['/name','/age','/salary','/role','/department','/hired-date','/status','/supervisor','/role-of-supervisor']";
    }

    @GetMapping("name")
    public String getEmpName(){
        return "Jayasekara";
    }

    @GetMapping("age")
    public Integer getEmpAge(){
        return 52;
    }

    @GetMapping("salary")
    public Double getEmpSalary(){
        return 250000.0;
    }

    @GetMapping("role")
    public String getEmpRole(){
        return "Senior HR Manager";
    }

    @GetMapping("department")
    public String getEmpDepartment(){
        return "HR Department";
    }

    @GetMapping("hired-date")
    public String getEmpHiredDate(){
        return "01-01-2015";
    }

    @GetMapping("status")
    public String getEmpStatus(){
        return "Full-time";
    }

    @GetMapping("supervisor")
    public String getEmpSupervisor(){
        return "Rathnayake";
    }

    @GetMapping("role-of-supervisor")
    public String getEmpSupervisorRole(){
        return "CEO";
    }
}
