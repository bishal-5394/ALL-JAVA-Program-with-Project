
package labtask.pkg7;


public class FireMonster extends Monster {
    
    private String power;

    public FireMonster(String name, String power) {
        super(name);
        this.power = power;
    }

    public void display() {
        System.out.println("Fire Monster Name: " + name + ", Power: " + power);
    }

    @Override
    public void attack() {
        System.out.println(name +" has attacking with fire power!");
    }
}
    

