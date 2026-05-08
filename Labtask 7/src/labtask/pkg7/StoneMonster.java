
package labtask.pkg7;


public class StoneMonster extends Monster {
    
     private String power;

    public StoneMonster(String name, String power) {
        super(name);
        this.power = power;
    }

    public void display() {
        System.out.println("Stone Monster Name: " + name + ", Power: " + power);
    }

    @Override
    public void attack() {
        System.out.println(name+" has attacking with stone power!");
    }
}
