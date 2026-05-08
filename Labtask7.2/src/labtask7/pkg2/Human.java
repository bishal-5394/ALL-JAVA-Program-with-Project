
package labtask7.pkg2;


public class Human extends Animal {
    
    @Override
  public void eat() {
        System.out.println("Human is eating.");
    }

    @Override
  public  void move() {
        System.out.println("Human can move.");
    }

   public void talk() {
        System.out.println("Human can talk.");
    }

    @Override
   public void life() {
        System.out.println("Human is living.");
    }
    
}
