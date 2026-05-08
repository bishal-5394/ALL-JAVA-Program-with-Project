
package labtask7.pkg2;


public class Bird extends Animal {
    
    @Override
   public void eat() {
        System.out.println("Bird can eat.");
    }

    @Override
  public  void move() {
        System.out.println("Bird is moving.");
    }

  public  void fly() {
        System.out.println("Birds can fly in the sky.");
    }

    @Override
   public void life() {
        System.out.println("Bird is living.");
    }
    
}
