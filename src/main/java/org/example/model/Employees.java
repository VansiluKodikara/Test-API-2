package org.example.model;

public class Employees {
    private String empName;
    private Integer empAge;
    private Double empSalary;
    private String empRole;

    public String getEmpName(){
        return empName;
    }
    public void setEmpName(String empName){
        this.empName=empName;
    }

    public Integer getEmpAge(){
        return empAge;
    }
    public void setEmpAge(Integer empAge){
        this.empAge=empAge;
    }

    public Double getEmpSalary(){
        return empSalary;
    }
    public void setEmpSalary(Double empSalary){
        this.empSalary=empSalary;
    }

    public String getEmpRole(){
        return empRole;
    }
    public void setEmpRole(String empRole){
        this.empRole=empRole;
    }
}
