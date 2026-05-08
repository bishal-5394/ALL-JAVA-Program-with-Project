
package labtask.pkg7;


public class MyClass {

    
    public static void main(String[] args) {
        
        
        FireMonster fireMonster = new FireMonster("Dinosaur", "Fire");
        StoneMonster stoneMonster = new StoneMonster("StoneMount", "Stone");
        WaterMonster waterMonster = new WaterMonster("AquaHydra", "Water");

        fireMonster.display();
        fireMonster.attack();

        stoneMonster.display();
        stoneMonster.attack();

        waterMonster.display();
        waterMonster.attack();  
    }
    
}
