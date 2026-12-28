import java.util.List;

public class BossEnemy extends Enemy{

    private int rageLevel;

    public BossEnemy(String name, int health, Weapon weapon, List<String> abilities, int rageLevel) {
        super(name, health, weapon, abilities);
        this.rageLevel = rageLevel;
    }

    public BossEnemy(BossEnemy otherBossEnemy) {
        super(otherBossEnemy);
        this.rageLevel = otherBossEnemy.rageLevel;
    }

    public int getRageLevel() {
        return rageLevel;
    }

    public void setRageLevel(int rageLevel) {
        this.rageLevel = rageLevel;
    }

    @Override
    public Enemy copy() {
        return new BossEnemy(this);
    }
}
