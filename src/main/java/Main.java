
/*************************************************************
* Main.java
* Entry point for the application
*************************************************************/

public class Main {
  public static void main(String[] args) {
    // Create a BMI object and display the result
    BMI person1 = new BMI(150.5, 69.25);
    System.out.println("Person 1 BMI: " + person1.getBMI());
    
    // You can add more functionality here as needed
  }
}
