package com.bvec.app;

import com.bvec.service.AdmissionService;

import java.awt.*;
import java.awt.event.*;

public class MainUI extends Frame implements ActionListener {

    Label titleLabel;
    Label nameLabel;
    Label ceeLabel;
    Label branchLabel;

    TextField nameField;
    TextField ceeField;

    Choice branchChoice;

    Button addButton;
    Button viewButton;

    TextArea outputArea;

    AdmissionService service;

    public MainUI() {

        service = new AdmissionService();

        setTitle("BVEC Admission Portal");

        setSize(500, 500);

        setLayout(null);

        // TITLE
        titleLabel = new Label("BVEC Admission Portal");
        titleLabel.setBounds(150, 50, 200, 30);
        add(titleLabel);

        // NAME
        nameLabel = new Label("Name:");
        nameLabel.setBounds(50, 100, 100, 30);
        add(nameLabel);

        nameField = new TextField();
        nameField.setBounds(170, 100, 200, 30);
        add(nameField);

        // CEE
        ceeLabel = new Label("CEE Score:");
        ceeLabel.setBounds(50, 150, 100, 30);
        add(ceeLabel);

        ceeField = new TextField();
        ceeField.setBounds(170, 150, 200, 30);
        add(ceeField);

        // BRANCH
        branchLabel = new Label("Branch:");
        branchLabel.setBounds(50, 200, 100, 30);
        add(branchLabel);

        branchChoice = new Choice();

        branchChoice.add("CSE");
        branchChoice.add("ETE");
        branchChoice.add("MECH");
        branchChoice.add("CIVIL");

        branchChoice.setBounds(170, 200, 200, 30);

        add(branchChoice);

        // BUTTONS
        addButton = new Button("Take Admission");
        addButton.setBounds(80, 260, 140, 40);
        add(addButton);

        viewButton = new Button("View Students");
        viewButton.setBounds(250, 260, 140, 40);
        add(viewButton);

        // OUTPUT AREA
        outputArea = new TextArea();
        outputArea.setBounds(50, 330, 380, 100);
        add(outputArea);

        // ACTIONS
        addButton.addActionListener(this);
        viewButton.addActionListener(this);

        // CLOSE WINDOW
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            try {

                String name = nameField.getText();

                int cee = Integer.parseInt(ceeField.getText());

                String branch =
                        branchChoice.getSelectedItem();

                String result =
                        service.takeAdmissionFromUI(
                                name,
                                cee,
                                branch
                        );

                outputArea.setText(result);

            } catch (Exception ex) {

                outputArea.setText(
                        "Invalid input"
                );
            }
        }

        if (e.getSource() == viewButton) {

            outputArea.setText(
                    service.getAllStudents()
            );
        }
    }

    public static void main(String[] args) {

        new MainUI();
    }
}