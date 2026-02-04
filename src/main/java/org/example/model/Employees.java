package org.example.model;

public class Employees {
    private String empName;
    private String empId;
    private Integer empAge;
    private Double empSalary;
    private String empRole;
    private String empDepartment;
    private String empHireDate;
    private String empStatus;
    private String empSupervisor;
    private String empSupervisorRole;

    public String getEmpName(){
        return empName;
    }
    public void setEmpName(String empName){
        this.empName=empName;
    }

    public String getEmpId(){
        return empId;
    }
    public void setEmpId(String empId){
        this.empId=empId;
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

    public String getEmpDepartment(){
        return empDepartment;
    }
    public void setEmpDepartment(String empDepartment){
        this.empDepartment=empDepartment;
    }

    public String getEmpHireDate(){
        return empHireDate;
    }
    public void setEmpHireDate(String empHireDate) {
        this.empHireDate = empHireDate;
    }

    public String getEmpStatus(){
        return empStatus;
    }
    public void setEmpStatus(String empStatus){
        this.empStatus=empStatus;
    }

    public String getEmpSupervisor(){
        return empSupervisor;
    }
    public void setEmpSupervisor(String empSupervisor){
        this.empSupervisor = empSupervisor;
    }

    public String getEmpSupervisorRole(){
        return empSupervisorRole;
    }
    public void setEmpSupervisorRole(String empSupervisorRole){
        this.empSupervisorRole=empSupervisorRole;
    }
}
