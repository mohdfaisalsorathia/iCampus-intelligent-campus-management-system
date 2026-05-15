package com.college.model;

public class Faculty {

    private int fId;
    private String name;
    private String email;
    private int deptId;
    private String deptName;   // ← THIS MUST EXIST

    public Faculty() {}

    public Faculty(String name, String email, int deptId) {
        this.name = name;
        this.email = email;
        this.deptId = deptId;
    }

    public int getFId() {
        return fId;
    }

    public void setFId(int fId) {
        this.fId = fId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    // ✅ IMPORTANT PART

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
}