

public class Car extends Vehicle {
       

    public Car(int speed) {
        
        super(speed);
    }

    public void display() {
        
        System.out.println("Car is moving at a speed of " + super.speed + " km/h.");
    }
  
    public static void main(String[] args) {
        
         Car c1 = new Car(100);
         c1.move();
         c1.display();
    }
        
  }
