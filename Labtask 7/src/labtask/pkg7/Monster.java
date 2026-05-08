
package labtask.pkg7;


public abstract class Monster {

    protected String name;

    public Monster(String name) {
        this.name = name;
    }

    public abstract void attack();
}
