package com.watertank;

//WaterTank.java
public abstract class WaterTank {
 protected int capacity;
 protected int currentLevel;
 
 public WaterTank(int capacity) {
     this.capacity = capacity;
     this.currentLevel = 0;
 }
 
 // Abstract methods to be implemented by subclasses
 public abstract void fillTank(int liters);
 public abstract void useWater(int liters);
 public abstract String checkStatus();
 
 // Getter methods
 public int getCapacity() {
     return capacity;
 }
 
 public int getCurrentLevel() {
     return currentLevel;
 }
 
 // Check if tank is full
 public boolean isFull() {
     return currentLevel == capacity;
 }
 
 // Check if tank is empty
 public boolean isEmpty() {
     return currentLevel == 0;
 }
}