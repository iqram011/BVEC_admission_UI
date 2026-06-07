package com.bvec.service;

import com.bvec.model.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AdmissionService {

    private Map<String, Branch> branches;

    public AdmissionService() {

        branches = new HashMap<>();

        branches.put("CSE", new Branch("CSE", 2));
        branches.put("ETE", new Branch("ETE", 2));
        branches.put("MECH", new Branch("MECH", 2));
        branches.put("CIVIL", new Branch("CIVIL", 2));
    }

    public void displayBranches() {

        for (Branch b : branches.values()) {
            b.display();
        }
    }

    public void takeAdmission(Scanner sc) {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter CEE Score: ");
        int cee = sc.nextInt();
        sc.nextLine();

        if (cee < 0 || cee > 100) {
            System.out.println("Invalid CEE Score");
            return;
        }

        System.out.println("\nAvailable Branches:");
        displayBranches();

        System.out.print("Enter Branch: ");
        String branchName = sc.nextLine().toUpperCase();

        Branch branch = branches.get(branchName);

        if (branch == null) {
            System.out.println("Invalid branch");
            return;
        }

        Student s = new Student(name, cee, branchName);

        if (branch.allotSeat(s)) {
            System.out.println("Admission successful");
        } else {
            System.out.println("No seats available");
        }
    }

    public void showAllStudents() {

        for (Branch b : branches.values()) {

            System.out.println("\nBranch: " + b.getName());

            b.displayAllStudents();
        }
    }

    public String takeAdmissionFromUI(
        String name,
        int cee,
        String branchName
) {

    if (cee < 0 || cee > 100) {
        return "Invalid CEE Score";
    }

    Branch branch = branches.get(branchName);

    if (branch == null) {
        return "Invalid Branch";
    }

    Student s =
            new Student(name, cee, branchName);

    if (branch.allotSeat(s)) {
        return "Admission Successful";
    }

    return "No seats available";
}

public String getAllStudents() {

    StringBuilder sb = new StringBuilder();

    for (Branch b : branches.values()) {

        sb.append("\nBranch: ")
          .append(b.getName())
          .append("\n");
    }

    return sb.toString();
}
}