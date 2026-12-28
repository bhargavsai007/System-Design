import java.util.HashMap;
import java.util.Map;

public class EnemyRegistry {

    private Map<String, Enemy> enemyMap;

    public EnemyRegistry() {
        this.enemyMap = new HashMap<>();
    }

    public void register(String key, Enemy enemy) {
        enemyMap.put(key, enemy);
    }

    public Enemy spawn(String key) {

        if(!enemyMap.containsKey(key)) {
            throw new RuntimeException("Enemy with key '" + key + "' is not registered.");
        }
        return enemyMap.get(key).copy();
    }

}
