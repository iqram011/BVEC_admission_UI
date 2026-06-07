package com.bvec.model;

public class Student {

    private String name;
    private int ceeScore;
    private String branch;

    public Student(String name, int ceeScore, String branch) {

        this.name = name;
        this.ceeScore = ceeScore;
        this.branch = branch;
    }

    public void display() {

        System.out.println(
                "Name: " + name +
                " | CEE Score: " + ceeScore +
                " | Branch: " + branch
        );
    }
}