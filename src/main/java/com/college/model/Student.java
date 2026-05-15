package com.college.model;

public class Student {

    private int sId;
    private String name;
    private String email;
    private int deptId;
    private int divisionId;

    public Student() {}

    public Student(String name, String email, int deptId, int divisionId) {
        this.name = name;
        this.email = email;
        this.deptId = deptId;
        this.divisionId = divisionId;
    }

    public int getSId() {
        return sId;
    }

    public void setSId(int sId) {
        this.sId = sId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getDeptId() {
        return deptId;
    }

    public int getDivisionId() {
        return divisionId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setDivisionId(int divisionId) {
        this.divisionId = divisionId;
    }
    
    private String deptName;
    private String divisionName;

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }

    public String getDivisionName() { return divisionName; }
    public void setDivisionName(String divisionName) { this.divisionName = divisionName; }
}
