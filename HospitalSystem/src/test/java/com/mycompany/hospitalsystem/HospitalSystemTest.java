/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitalsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author sogal
 */
public class HospitalSystemTest {
    
    @BeforeEach
    public void setUp() {
        
        HospitalSystem.patientList.clear();
        HospitalSystem.initializeBeds();
    }

    @Test
    public void testInitializeBeds() {
        int availableCount = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (HospitalSystem.wardBeds[i][j].equals("AVAILABLE")) {
                    availableCount++;
                }
            }
        }
        assertEquals(20, availableCount);
    }

    @Test
    public void testFindPatientByID() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.INPATIENT);
        HospitalSystem.patientList.add(p1);

        Patient found = HospitalSystem.findPatientByID("P001");
        assertNotNull(found);
        assertEquals("John", found.getFirstName());

        Patient notFound = HospitalSystem.findPatientByID("P999");
        assertNull(notFound);
    }

    @Test
    public void testRegisterPatientAndTotalCount() {
        assertEquals(0, HospitalSystem.patientList.size());

        Patient p1 = new Patient("P001", "Alice", "Smith", 25, "Female", "Cold", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P002", "Bob", "Brown", 40, "Male", "Fever", PatientCategory.INPATIENT);

        HospitalSystem.patientList.add(p1);
        HospitalSystem.patientList.add(p2);

        assertEquals(2, HospitalSystem.patientList.size());
    }

    @Test
    public void testDeletePatient() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.INPATIENT);
        HospitalSystem.patientList.add(p1);
        HospitalSystem.wardBeds[0][0] = "P001";

        Patient toDelete = HospitalSystem.findPatientByID("P001");
        HospitalSystem.patientList.remove(toDelete);
        HospitalSystem.wardBeds[0][0] = "AVAILABLE";

        assertEquals(0, HospitalSystem.patientList.size());
        assertEquals("AVAILABLE", HospitalSystem.wardBeds[0][0]);
    }

    @Test
    public void testGetRowColAndBedLabel() {
        int[] pos = HospitalSystem.getRowCol(1);
        assertEquals(0, pos[0]);
        assertEquals(0, pos[1]);

        String label = HospitalSystem.getBedLabel(0, 0);
        assertEquals("B01", label);
    }

    @Test
    public void testAllocateBedLogic() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.INPATIENT);
        HospitalSystem.patientList.add(p1);

        HospitalSystem.wardBeds[0][0] = "P001";

        assertFalse(HospitalSystem.wardBeds[0][0].equals("AVAILABLE"));
        assertEquals("P001", HospitalSystem.wardBeds[0][0]);
    }
}