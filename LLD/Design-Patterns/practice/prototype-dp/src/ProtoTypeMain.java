import java.util.List;

public class ProtoTypeMain {

    public static void main(String[] args) {

        EnemyRegistry registry = new EnemyRegistry();
        registry.register("orc", new Enemy("Orc", 100,
                new Weapon("Axe", 20),
                 List.of("Charge")
                )
        );

        registry.register("boss", new BossEnemy("Dragon", 500,
                new Weapon("Fire Breath", 50),
                List.of("Fly", "Tail Swipe"),
                10
        ));

        Enemy first = registry.spawn("orc");
        Enemy second = registry.spawn("orc");

        Enemy boss1 = registry.spawn("boss");

        first.getWeapon().setDamage(99);
        first.addAbility("Roar");

        System.out.println(first);
        System.out.println(second);   // still damage 20, only "Charge"
        System.out.println(boss1);    // still damage 50, only "Fly", "Tail Swipe"
        System.out.println("Boss Rage Level: " + ((BossEnemy) boss1).getRageLevel());
    }
}
