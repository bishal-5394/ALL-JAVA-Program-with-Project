
package labtask.pkg7;


public class WaterMonster extends Monster {
    
     private String power;

    public WaterMonster(String name, String power) {
        
        super(name);
        this.power = power;
    }

    public void display() {
        System.out.println("Water Monster Name: " + name + ", Power: " + power);
    }

    @Override
    public void attack() {
        System.out.println(name+" has attacking with water power!");
    }
    
}
