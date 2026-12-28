import java.util.ArrayList;
import java.util.List;

public class Enemy implements Prototype<Enemy> {

    private String name;
    private int health;
    private Weapon weapon;
    private List<String> abilities;

    public Enemy(String name, int health, Weapon weapon, List<String> abilities) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
        this.abilities = abilities;
    }

    public Enemy (Enemy otherEnemy) {
        this.name = otherEnemy.name;
        this.health = otherEnemy.health;
        this.weapon = otherEnemy.weapon.copy();
        this.abilities = new ArrayList<>(otherEnemy.abilities);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public List<String> getAbilities() {
        return abilities;
    }

    public void setAbilities(List<String> abilities) {
        this.abilities = abilities;
    }

    public void addAbility(String ability) {
        this.abilities.add(ability);
    }

    @Override
    public Enemy copy() {
        return new Enemy(this);
    }

    @Override
    public String toString() {
        return "Enemy{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", weapon=" + weapon +
                ", abilities=" + abilities +
                '}';
    }
}
