
package labtask7.pkg2;


public class Lion extends Animal {
    
    @Override
   public void eat() {
        System.out.println("Lion can eat.");
    }

    @Override
  public  void move() {
        System.out.println("Lion is moving.");
    }

    public void hunt() {
        System.out.println("Lion can hunt other animal.");
    }

    @Override
  public  void life() {
        System.out.println("Lion lives in Forest.");
    }
    
}
