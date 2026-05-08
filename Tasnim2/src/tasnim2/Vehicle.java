
package tasnim2;


public abstract class Vehicle {

    
   public void Vehicle()
   {
       System.out.println("Vehicle has been created in this constructor");
   }
   
   public abstract void move();
   
   public  void carry()
   {
       System.out.println("Vehicles can carry loads");
   }
}
