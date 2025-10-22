package com.watertank;

//WaterTankProgram.java
import javax.swing.JOptionPane;

public class WaterTankProgram {
 public static void main(String[] args) {
     WaterTank tank = null;
     
     // Step 1: Choose tank type
     String[] options = {"HomeTank (200L)", "BuildingTank (1000L)"};
     int choice = JOptionPane.showOptionDialog(null,
         "Select the type of water tank:",
         "Water Tank Selection",
         JOptionPane.DEFAULT_OPTION,
         JOptionPane.QUESTION_MESSAGE,
         null,
         options,
         options[0]);
     
     // Create the appropriate tank
     if (choice == 0) {
         tank = new HomeTank();
         JOptionPane.showMessageDialog(null, 
             "HomeTank selected!\nCapacity: 200 liters");
     } else if (choice == 1) {
         tank = new BuildingTank();
         JOptionPane.showMessageDialog(null, 
             "BuildingTank selected!\nCapacity: 1000 liters");
     } else {
         JOptionPane.showMessageDialog(null, "No tank selected. Program ended.");
         return;
     }
     
     // Main loop - continue until tank is full or empty
     while (!tank.isFull() && !tank.isEmpty() || tank.getCurrentLevel() == 0 && !hasPerformedOperation(tank)) {
         String[] actions = {"Fill Tank", "Use Water", "Check Status", "Exit"};
         int action = JOptionPane.showOptionDialog(null,
             "Current Water Level: " + tank.getCurrentLevel() + "/" + tank.getCapacity() + " liters\n\n" +
             "What would you like to do?",
             "Water Tank Operations",
             JOptionPane.DEFAULT_OPTION,
             JOptionPane.INFORMATION_MESSAGE,
             null,
             actions,
             actions[0]);
         
         switch (action) {
             case 0: // Fill Tank
                 if (tank.isFull()) {
                     JOptionPane.showMessageDialog(null, "Tank is already full!");
                     break;
                 }
                 String fillInput = JOptionPane.showInputDialog(null, 
                     "Enter liters to fill:", 
                     "Fill Tank", 
                     JOptionPane.QUESTION_MESSAGE);
                 
                 if (fillInput != null && !fillInput.trim().isEmpty()) {
                     try {
                         int liters = Integer.parseInt(fillInput);
                         tank.fillTank(liters);
                     } catch (NumberFormatException e) {
                         JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number.");
                     }
                 }
                 break;
                 
             case 1: // Use Water
                 if (tank.isEmpty()) {
                     JOptionPane.showMessageDialog(null, "Tank is already empty!");
                     break;
                 }
                 String useInput = JOptionPane.showInputDialog(null, 
                     "Enter liters to use:", 
                     "Use Water", 
                     JOptionPane.QUESTION_MESSAGE);
                 
                 if (useInput != null && !useInput.trim().isEmpty()) {
                     try {
                         int liters = Integer.parseInt(useInput);
                         tank.useWater(liters);
                     } catch (NumberFormatException e) {
                         JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number.");
                     }
                 }
                 break;
                 
             case 2: // Check Status
                 String status = tank.checkStatus();
                 JOptionPane.showMessageDialog(null, 
                     "Tank Status: " + status + "\n" +
                     "Current Level: " + tank.getCurrentLevel() + "/" + tank.getCapacity() + " liters");
                 break;
                 
             case 3: // Exit
             case JOptionPane.CLOSED_OPTION:
                 JOptionPane.showMessageDialog(null, "Program ended by user.");
                 return;
         }
         
         // Check if tank is full or empty after operation
         if (tank.isFull()) {
             JOptionPane.showMessageDialog(null, 
                 "Tank is Full! Program ended.\n" +
                 "Final Level: " + tank.getCurrentLevel() + "/" + tank.getCapacity() + " liters");
             break;
         } else if (tank.isEmpty() && tank.getCurrentLevel() == 0) {
             JOptionPane.showMessageDialog(null, 
                 "Tank is Empty! Program ended.\n" +
                 "Final Level: " + tank.getCurrentLevel() + "/" + tank.getCapacity() + " liters");
             break;
         }
     }
 }
 
 // Helper method to check if at least one operation has been performed
 private static boolean hasPerformedOperation(WaterTank tank) {
     return tank.getCurrentLevel() > 0;
 }
}