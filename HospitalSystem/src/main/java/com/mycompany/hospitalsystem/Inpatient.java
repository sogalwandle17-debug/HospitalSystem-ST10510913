/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;

/**
 *
 * @author sogal
 */
public class Inpatient extends Patient{
    // this is additional info for inpatient solely
    private String wardNumber;
    private String bedNumber;

    // Constructor
    public Inpatient(String patientID, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory category, String wardNumber, String bedNumber) {
        super(patientID, firstName, lastName, age, gender, medicalCondition, category);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters
    public String getWardNumber() {
        return wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    // Override displayDetails
    @Override
    public void displayDetails() {
        // patient details
        System.out.println("----------------------------------");
        System.out.println("Patient ID: " + getPatientID());
        System.out.println("Name: " + getFirstName() + " " + getLastName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Medical Condition: " + getMedicalCondition());
        System.out.println("Category: " + getCategory());
        // inpatient extra info
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Bed Number: " + bedNumber);
        System.out.println("----------------------------------");
    }
}
    

