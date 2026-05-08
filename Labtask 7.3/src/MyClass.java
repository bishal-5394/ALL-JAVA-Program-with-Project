
public class MyClass {

   
    public static void main(String[] args) {
        
    CDPlayer cd = new CDPlayer("CD Player Bishal");
    DVDPlayer dvd = new DVDPlayer("DVD Player John");

    cd.play();
    cd.audio();
    cd.pause();
    cd.reverse();
    cd.stop();

    dvd.play();
    dvd.video();
    dvd.pause();
    dvd.reverse();
    dvd.stop();
    }
}
