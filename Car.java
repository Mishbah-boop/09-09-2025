public class Car {
  // properties
  int numDoors;
  boolean isElectric;

  // Constructor
  public Car() {
    numDoors = 4;
    isElectric = false;
  }

  // Constructor parameters
  public Car(int numDoors, boolean isElectric) {
    this.numDoors = numDoors;
    this.isElectric = isElectric;
  }

  // method
  public void print() {
    System.out.println("Number of Doors: " + numDoors);
    System.out.println("Is Electric: " + isElectric);
  }
}