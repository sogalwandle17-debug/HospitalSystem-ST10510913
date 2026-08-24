/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalsystem;

/**
 *
 * @author sogal
 */import java.util.*;

public class HospitalSystem {
  
    public static ArrayList<Patient> patientList = new ArrayList<>();
    public static String[][] wardBeds = new String[4][5];
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBeds();
        int choice;
        do {
            System.out.println("\n===== HOSPITAL SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Allocate Bed");
            System.out.println("6. Release Bed");
            System.out.println("7. Display Ward Layout");
            System.out.println("8. Display All Registered Patients");
            System.out.println("9. Display All Available Beds");
            System.out.println("10. Display All Occupied Beds");
            System.out.println("11. Display Total Number of Patients");
            System.out.println("12. Display Total Number of Occupied Beds");
            System.out.println("13. Display Ward Occupancy Percentage");
            System.out.println("14. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                choice = -1;
            }
            switch (choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: allocateBed(); break;
                case 6: releaseBed(); break;
                case 7: displayWardLayout(); break;
                case 8: displayAllPatients(); break;
                case 9: displayAvailableBeds(); break;
                case 10: displayOccupiedBeds(); break;
                case 11: displayTotalPatients(); break;
                case 12: displayTotalOccupiedBeds(); break;
                case 13: displayOccupancyPercentage(); break;
                case 14: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice!= 14);
    }

    public static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        if (findPatientByID(id)!= null) {
            System.out.println("Patient ID already exists!");
            return;
        }
        System.out.print("Enter First Name: ");
        String fn = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String ln = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();
        System.out.print("Enter Category: 1-INPATIENT, 2-OUTPATIENT, 3-EMERGENCY: ");
        int catChoice = Integer.parseInt(scanner.nextLine());
        PatientCategory cat = PatientCategory.OUTPATIENT;
        if (catChoice == 1) cat = PatientCategory.INPATIENT;
        else if (catChoice == 3) cat = PatientCategory.EMERGENCY;
        patientList.add(new Patient(id, fn, ln, age, gender, condition, cat));
        System.out.println("Patient registered successfully!");
    }

    public static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine();
        Patient p = findPatientByID(id);
        if (p!= null) p.displayDetails();
        else System.out.println("Patient not found!");
    }

    public static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();
        Patient p = findPatientByID(id);
        if (p == null) {
            System.out.println("Patient not found!");
            return;
        }
        System.out.print("Enter new First Name: ");
        p.setFirstName(scanner.nextLine());
        System.out.print("Enter new Last Name: ");
        p.setLastName(scanner.nextLine());
        System.out.println("Patient updated!");
    }

    public static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();
        Patient p = findPatientByID(id);
        if (p!= null) {
            for (int i = 0; i < wardBeds.length; i++) {
                for (int j = 0; j < wardBeds[i].length; j++) {
                    if (wardBeds[i][j].equals(id)) wardBeds[i][j] = "AVAILABLE";
                }
            }
            patientList.remove(p);
            System.out.println("Patient deleted and bed released!");
        } else {
            System.out.println("Patient not found!");
        }
    }

    public static Patient findPatientByID(String id) {
        for (Patient p : patientList) {
            if (p.getPatientID().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    public static void initializeBeds() {
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                wardBeds[i][j] = "AVAILABLE";
            }
        }
    }

    public static int[] getRowCol(int bedNumber) {
        int row = (bedNumber - 1) / 5;
        int col = (bedNumber - 1) % 5;
        return new int[]{row, col};
    }

    public static String getBedLabel(int row, int col) {
        int bedNum = (row * 5) + col + 1;
        return (bedNum < 10)? "B0" + bedNum : "B" + bedNum;
    }

    public static void allocateBed() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        Patient p = findPatientByID(id);
        if (p == null) {
            System.out.println("Patient not found!");
            return;
        }
        if (p.getCategory()!= PatientCategory.INPATIENT) {
            System.out.println("Only Inpatients can get a bed!");
            return;
        }
        System.out.print("Enter Bed Number 1-20: ");
        int bedNum = Integer.parseInt(scanner.nextLine());
        if (bedNum < 1 || bedNum > 20) {
            System.out.println("Invalid bed number!");
            return;
        }
        int[] pos = getRowCol(bedNum);
        if (wardBeds[pos[0]][pos[1]].equals("AVAILABLE")) {
            wardBeds[pos[0]][pos[1]] = id;
            System.out.println("Bed " + getBedLabel(pos[0], pos[1]) + " allocated to " + p.getFirstName());
        } else {
            System.out.println("Bed is already occupied!");
        }
    }

    public static void releaseBed() {
        System.out.print("Enter Bed Number 1-20: ");
        int bedNum = Integer.parseInt(scanner.nextLine());
        int[] pos = getRowCol(bedNum);
        if (!wardBeds[pos[0]][pos[1]].equals("AVAILABLE")) {
            System.out.println("Bed " + getBedLabel(pos[0], pos[1]) + " released.");
            wardBeds[pos[0]][pos[1]] = "AVAILABLE";
        } else {
            System.out.println("Bed is already available.");
        }
    }

    public static void displayWardLayout() {
        System.out.println("\n===== WARD LAYOUT =====");
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                String label = getBedLabel(i, j);
                System.out.print(label + (wardBeds[i][j].equals("AVAILABLE")? "[ ] " : "[X] "));
            }
            System.out.println();
        }
    }

    public static void displayAllPatients() {
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        patientList.sort(Comparator.comparing(Patient::getLastName));
        System.out.println("\n===== ALL REGISTERED PATIENTS (Sorted by Last Name) =====");
        for (Patient p : patientList) p.displayDetails();
    }

    public static void displayAvailableBeds() {
        System.out.println("\n===== AVAILABLE BEDS =====");
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                if (wardBeds[i][j].equals("AVAILABLE")) System.out.print(getBedLabel(i, j) + " ");
            }
        }
        System.out.println();
    }

    public static void displayOccupiedBeds() {
        System.out.println("\n===== OCCUPIED BEDS =====");
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                if (!wardBeds[i][j].equals("AVAILABLE")) {
                    Patient p = findPatientByID(wardBeds[i][j]);
                    System.out.println(getBedLabel(i, j) + " - " + (p!= null? p.getFirstName() + " " + p.getLastName() : wardBeds[i][j]));
                }
            }
        }
    }

    public static void displayTotalPatients() {
        System.out.println("\nTotal Number of Registered Patients: " + patientList.size());
    }

    public static void displayTotalOccupiedBeds() {
        int occupied = 0;
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                if (!wardBeds[i][j].equals("AVAILABLE")) occupied++;
            }
        }
        System.out.println("\nTotal Number of Occupied Beds: " + occupied);
    }

    public static void displayOccupancyPercentage() {
        int totalBeds = 20;
        int occupied = 0;
        for (int i = 0; i < wardBeds.length; i++) {
            for (int j = 0; j < wardBeds[i].length; j++) {
                if (!wardBeds[i][j].equals("AVAILABLE")) occupied++;
            }
        }
        double percentage = (occupied * 100.0) / totalBeds;
        System.out.println("\n===== WARD OCCUPANCY =====");
        System.out.println("Total Beds: " + totalBeds);
        System.out.println("Occupied: " + occupied);
        System.out.println("Available: " + (totalBeds - occupied));
        System.out.printf("Occupancy Percentage: %.2f%%\n", percentage);
    }
}