package com.watertank;

//BuildingTank.java
import javax.swing.JOptionPane;

public class BuildingTank extends WaterTank {
 
 public BuildingTank() {
     super(1000); // Building tank capacity: 1000 liters
 }
 
 @Override
 public void fillTank(int liters) {
     if (liters <= 0) {
         JOptionPane.showMessageDialog(null, "Invalid amount! Please enter a positive number.");
         return;
     }
     
     int availableSpace = capacity - currentLevel;
     
     if (liters > availableSpace) {
         currentLevel = capacity;
         JOptionPane.showMessageDialog(null, 
             "Only " + availableSpace + " liters could be added (tank full).\n" +
             "Current level: " + currentLevel + "/" + capacity + " liters");
     } else {
         currentLevel += liters;
         JOptionPane.showMessageDialog(null, 
             liters + " liters added.\n" +
             "Current level: " + currentLevel + "/" + capacity + " liters");
     }
 }
 
 @Override
 public void useWater(int liters) {
     if (liters <= 0) {
         JOptionPane.showMessageDialog(null, "Invalid amount! Please enter a positive number.");
         return;
     }
     
     if (liters > currentLevel) {
         int used = currentLevel;
         currentLevel = 0;
         JOptionPane.showMessageDialog(null, 
             "Only " + used + " liters available (tank empty).\n" +
             "Current level: " + currentLevel + "/" + capacity + " liters");
     } else {
         currentLevel -= liters;
         JOptionPane.showMessageDialog(null, 
             liters + " liters used.\n" +
             "Current level: " + currentLevel + "/" + capacity + " liters");
     }
 }
 
 @Override
 public String checkStatus() {
     if (currentLevel == 0) {
         return "Tank is Empty";
     } else if (currentLevel == capacity) {
         return "Tank is Full";
     } else {
         return "Tank is In Use";
     }
 }
}