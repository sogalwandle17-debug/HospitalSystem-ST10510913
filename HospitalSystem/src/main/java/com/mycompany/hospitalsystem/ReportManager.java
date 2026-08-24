/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;

/**
 *
 * @author sogal
 */import java.util.ArrayList;
public class ReportManager {

    private ArrayList<Patient> patientList;
    private String[][] wardBeds;

    // constructor
    public ReportManager(ArrayList<Patient> patientList, String[][] wardBeds) {
        this.patientList = patientList;
        this.wardBeds = wardBeds;
    }

    public void generateAllPatientsReport() {
        System.out.println("\n===== ALL PATIENTS REPORT =====");
        if (patientList.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        for (int i = 0; i < patientList.size(); i++) {
            patientList.get(i).displayDetails();
        }
        System.out.println("Total Patients: " + patientList.size());
    }

    public void generateCategoryReport() {
        System.out.println("\n===== PATIENT CATEGORY REPORT =====");
        int inpatientCount = 0;
        int outpatientCount = 0;
        int emergencyCount = 0;
        for (Patient p : patientList) {
            if (p.getCategory() == PatientCategory.INPATIENT) inpatientCount++;
            else if (p.getCategory() == PatientCategory.OUTPATIENT) outpatientCount++;
            else if (p.getCategory() == PatientCategory.EMERGENCY) emergencyCount++;
        }
        System.out.println("Inpatient: " + inpatientCount);
        System.out.println("Outpatient: " + outpatientCount);
        System.out.println("Emergency: " + emergencyCount);
    }

    public void generateBedOccupancyReport() {
        System.out.println("\n===== BED OCCUPANCY REPORT =====");
        int occupied = 0;
        int available = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (wardBeds[i][j].equals("AVAILABLE")) available++;
                else {
                    occupied++;
                    System.out.println("Bed W" + (i+1) + "-B" + (j+1) + " : " + wardBeds[i][j]);
                }
            }
        }
        System.out.println("Total Beds: 20 | Occupied: " + occupied + " | Available: " + available);
    }
}



