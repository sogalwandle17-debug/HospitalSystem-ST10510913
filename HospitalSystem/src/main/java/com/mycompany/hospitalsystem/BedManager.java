/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystem;

/**
 *
 * @author sogal
 */import java.util.*;
public class BedManager {
 // The 2D array is for 20 beds, 4 rows and 5 columns
 private static String[][] wardBeds = new String[4][5];

 public BedManager() {
 initializeBeds(); // fisrt place all the AVAILABLE beds
 }

 // place the beds to be "AVAILABLE" at start
 public void initializeBeds() {
 for(int i = 0; i < wardBeds.length; i++) {
 for(int j = 0; j < wardBeds[i].length; j++) {
 wardBeds[i][j] = "AVAILABLE";
 }
 }
 }

 // The bed digits should be 1-20 in rows and columns
 public int[] getRowCol(int bedNumber) {
 int row = (bedNumber - 1) / 5;
 int col = (bedNumber - 1) % 5;
 return new int[]{row, col};
 }

 // change the rows and colums to bed label B01 - B20
 public String getBedLabel(int row, int col) {
 int bedNum = (row * 5) + col + 1;
 if(bedNum < 10) {
 return "B0" + bedNum;
 } else {
 return "B" + bedNum;
 }
 }

 // Assign beds
 public void allocateBed(String id) {
 System.out.print("Enter Bed Number to allocate 1-20: ");
 Scanner scanner = new Scanner(System.in);
 int bedNum = scanner.nextInt();
 scanner.nextLine();

 if(bedNum < 1 || bedNum > 20) {
 System.out.println("Invalid bed number!");
 return;
 }

 int[] pos = getRowCol(bedNum);
 int row = pos[0];
 int col = pos[1];

 if(wardBeds[row][col].equals("AVAILABLE")) {
 wardBeds[row][col] = id;
 System.out.println("Bed " + getBedLabel(row, col) + " allocated to " + id);
 } else {
 System.out.println("Error: Bed is already occupied!");
 }
 }

 
 public void releaseBed() {
 System.out.print("Enter Bed Number to release 1-20: ");
 Scanner scanner = new Scanner(System.in);
 int bedNum = scanner.nextInt();
 scanner.nextLine();

 int[] pos = getRowCol(bedNum);
 int row = pos[0];
 int col = pos[1];

 if(!wardBeds[row][col].equals("AVAILABLE")) {
 System.out.println("Bed " + getBedLabel(row, col) + " is now released.");
 wardBeds[row][col] = "AVAILABLE";
 } else {
 System.out.println("This bed is already available.");
 }
 }

 // Display layout
 public void displayWardLayout() {
 System.out.println("\n===== WARD LAYOUT =====");
 for(int i = 0; i < wardBeds.length; i++) {
 for(int j = 0; j < wardBeds[i].length; j++) {
 String label = getBedLabel(i, j);
 if(wardBeds[i][j].equals("AVAILABLE")) {
 System.out.print(label + "[ ] ");
 } else {
 System.out.print(label + "[X] ");
 }
 }
 System.out.println();
 }
 }
}
