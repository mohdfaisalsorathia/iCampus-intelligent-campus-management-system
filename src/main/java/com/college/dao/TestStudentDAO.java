package com.college.dao;

import com.college.model.Student;

public class TestStudentDAO {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s = new Student("Backend Test", "backend@gmail.com", 1, 1);

        boolean result = dao.addStudent(s);

        if (result) {
            System.out.println("Student Inserted Successfully!");
        } else {
            System.out.println("Insertion Failed!");
        }
    }
}
