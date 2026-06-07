package com.bvec.model;

import java.util.HashMap;
import java.util.Map;

public class Branch {

    private String name;
    private int totalSeats;
    private int availableSeats;

    private Map<Integer, Semester> semesters;

    public Branch(String name, int totalSeats) {

        this.name = name;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;

        semesters = new HashMap<>();

        for (int i = 1; i <= 8; i++) {
            semesters.put(i, new Semester(i));
        }
    }

    public String getName() {
        return name;
    }

    public boolean allotSeat(Student s) {

        if (availableSeats > 0) {

            availableSeats--;

            semesters.get(1).addStudent(s);

            return true;
        }

        return false;
    }

    public void display() {

        System.out.println(
                name +
                " | Total Seats: " + totalSeats +
                " | Available Seats: " + availableSeats
        );
    }

    public void displayAllStudents() {

        for (Semester sem : semesters.values()) {
            sem.displayStudents();
        }
    }
}