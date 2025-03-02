/*************************************************************
* BMI.java
* Class that calculates BMI
* John Young
* ID# 001145530
* Advanced Java Programming - BCIS 3342 - 021
* Unit 9 Assignment
* Due Date: March 30, 2025
*************************************************************/

public class BMI {
  // Instance variables
  private double weight;
  private double height;
  private double bmi;
  
  // Constructor
  public BMI(double weight, double height) {
    this.weight = weight;
    this.height = height;
    this.bmi = calculateBMI();
  }
  // Accessor methods
  public double getWeight() {
    return weight;
  }
  public double getHeight() {
    return height;
  }
  public double getBMI() {
    return bmi;
  }
  // Mutator methods
  public void setWeight(double weight){
    this.weight = weight;
  }
  public void setHeight(double height){
    this.height = height;
  }
  public void setBMI(double bmi){
    this.bmi = bmi;
  }
  // Calculate BMI using the formula:
  // BMI = (weight in pounds * 703) / (height in inches * height in inches)
  public double calculateBMI() {
    return (703 * weight) / (height * height);
  }
  
  
  public static void main(String[] args) {
    BMI person1 = new BMI(150.5, 69.25);
    System.out.println("Person 1 BMI: " + person1.getBMI());
  }
}