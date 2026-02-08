/*************************************************************
* Main.java
* Driver for  BodyMassIndex Class
* John Young
* 
* Advanced Java Programming - BCIS 3342 - 021
* Unit 9 Assignment
* Due Date: March 30, 2025
*************************************************************/
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
 
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);  // Create a Scanner object

    // Declare variables
    double weight = 0.0;
    double height = 0.0;
    double bmi;
    int heightInFeet = 0;   // Height in feet for 2nd PGM option
    double heightInInches = 0.0;  // Height in inches for 2nd PGM option
    String feet = "no";  // String to indicate height in feet or inches
    Boolean goodHeight = false;  // Boolean to indicate if data is good
    Boolean goodWeight = false;  // Boolean to indicate if data is good

    System.out.println("Welcome to the Body Mass Index Calculator");

    // Ask if the user wants to use feet or inches for height
    do {
      System.out.print("Would you like to enter your height in feet? (yes/no) ");
      feet = input.next();
    } while (!feet.equalsIgnoreCase("yes") && !feet.equalsIgnoreCase("no"));
    
    if (feet.equals("no")){
      // Get user input of height in inches
      while (!goodHeight) {
        System.out.print("Enter height in inches: ");
        try {
          height = input.nextDouble();
            goodHeight = true;
        }
        catch (InputMismatchException ime) {
          System.out.println("Invalid input. Please enter a number.\n");
          input.nextLine();
        }
      }
      // Get user input of weight in pounds
      while (!goodWeight) {
          System.out.print("Enter weight in pounds: ");
          try {
              weight = input.nextDouble();
              goodWeight = true;
          }
          catch (InputMismatchException ime) {
            System.out.println("Invalid input. Please enter a number.\n");
            input.nextLine();
          }
      }
    } else {
      // Get user input of height in feet
      while (!goodHeight) {
        System.out.print("Enter height using feet space inches (e.g., 5 6.25): ");
        try {
          heightInFeet = input.nextInt();
          heightInInches = input.nextDouble();
          goodHeight = true;
        }
        catch (InputMismatchException ime) {
          System.out.println("Invalid input. Please enter a number.\n");
          input.nextLine();
        }
      }
      
      // Calculate total height in inches
      height = (heightInFeet * 12) + heightInInches;
      
      // Get user input of weight in pounds
      while (!goodWeight) {
        System.out.print("Enter weight in pounds: ");
        try {
          weight = input.nextDouble();
          goodWeight = true;
        }
        catch (InputMismatchException ime) {
          System.out.println("Invalid input. Please enter a number.\n");
          input.nextLine();
        }
      }
    }
    input.close();  // Close Scanner
    
    bmi = (703 * weight) / (height * height);  // Calculate BMI
    
    // Output results
    if (feet.equals("no")) {
      System.out.printf("height: %.2f\"\n", height); // result in inches
    } else {
      //result in feet
      System.out.printf("height: %d'-%.2f\"\n", heightInFeet, heightInInches);
    }
    System.out.printf("weight: %.1f pounds\n", weight); // result in pounds
    System.out.printf("body mass index = %.1f\n", bmi);  // resulting BMI
  }  // End main method
}  // End of Main class