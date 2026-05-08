
public class Volvo extends Vehicle implements Driver {
      
    double price;

    public Volvo(double price, String model) {
        
        super(model);
        this.price = price;    
    }
    
    @Override
    public void startEngine() {
        System.out.println("Starting engine of Volvo " +model+ " Which Price : "+price);
    }

    @Override
    public void stopEngine() {
        System.out.println("Stopping engine of Volvo " +model);
    }

    @Override
   public void move() {
        System.out.println("Moving Volvo " +model+ " Which Price : " +price);
    }

    @Override
    public void controlSpeed() {
        System.out.println("Controlling speed of Volvo " +model);
    }

    public static void main(String[] args) {
        
        Volvo v = new Volvo(10000.0, "SuperX75");
        
        v.startEngine();
        v.move();
        v.controlSpeed();
        v.stopEngine();
    }
}
 



