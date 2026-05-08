
public class DVDPlayer implements Player {
  private String name;

  public DVDPlayer(String name) {
    this.name = name;
  }

  public void play() {
    System.out.println(name+" Playing DVD.");
  }

  public void stop() {
    System.out.println(name+" Stopping DVD.");
  }

  public void pause() {
    System.out.println(name+" Pausing DVD.");
  }

  public void reverse() {
    System.out.println(name+" Reversing DVD.");
  }

  public void video() {
    System.out.println(name+" DVD video is playing.");
  }
    
}
