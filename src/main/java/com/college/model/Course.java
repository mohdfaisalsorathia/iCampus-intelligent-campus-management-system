package com.college.model;
public class Course {

    private int cId;
    private String name;
    private int deptId;
    private String deptName;

    public Course() {}

    public Course(String name, int deptId) {
        this.name = name;
        this.deptId = deptId;
    }

    public int getCId() { return cId; }
    public void setCId(int cId) { this.cId = cId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getDeptId() { return deptId; }
    public void setDeptId(int deptId) { this.deptId = deptId; }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
}