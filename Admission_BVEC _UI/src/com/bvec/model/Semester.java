package com.bvec.model;

import java.util.ArrayList;
import java.util.List;

public class Semester {

    private int semNumber;
    private List<Student> students;

    public Semester(int semNumber) {

        this.semNumber = semNumber;

        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayStudents() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students in Semester " + semNumber
            );

            return;
        }

        System.out.println(
                "Semester " + semNumber + " Students:"
        );

        for (Student s : students) {
            s.display();
        }
    }
}