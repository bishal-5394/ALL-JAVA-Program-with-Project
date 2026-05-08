
package labtask7.pkg2;


public class Main {

   
    public static void main(String[] args) {
      
        Human human = new Human();
        Lion lion = new Lion();
        Bird bird = new Bird();

        human.eat();
        human.move();
        human.talk();
        human.life(); 

        lion.eat();
        lion.move();
        lion.hunt();
        lion.life(); 

        bird.eat();
        bird.move();
        bird.fly();
        bird.life();
    }
}
