

public class CDPlayer implements Player {
    
  private String name;

  public CDPlayer(String name) {
    this.name = name;
  }

  public void play() {
    System.out.println(name+" Playing CD.");
  }

  public void stop() {
    System.out.println(name+" Stopping CD.");
  }

  public void pause() {
    System.out.println(name+" Pausing CD.");
  }

  public void reverse() {
    System.out.println(name+" Reversing CD.");
  }

  public void audio() {
    System.out.println(name+" CD audio is playing.");
  }
    
}
