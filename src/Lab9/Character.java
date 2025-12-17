package Lab9;

public class Character {
    private String name;
    private int currentHp;

    public Character(String name, int currentHp){
        this.name = name;
        this.currentHp = currentHp;
    }

    public String getName() {
        return name;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int newHp) {
        this.currentHp = newHp;
    }

    @Override
    public String toString() {
        return name + " (HP: " + currentHp + ")";
    }
}
