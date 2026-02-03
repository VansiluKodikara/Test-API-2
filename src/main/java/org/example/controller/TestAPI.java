package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestAPI {

    @GetMapping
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
}
