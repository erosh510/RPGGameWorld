public class Main {
    public static void main(String[] args) {

        Weapon sword = new Weapon("Iron Sword", 15, "COMMON", 10);
        Weapon staff = new Weapon("Fire Staff", 25, "RARE", 8);
        Weapon blade = new Weapon("Dragon Blade", 40, "LEGENDARY", 12);

        Hero arthur = new Hero("Arthur", 5, 120, 10);
        Hero merlin = new Hero("Merlin", 3, 80, 8, staff);
        Hero rookie = new Hero();
        rookie.setName("Rookie");

        arthur.equipWeapon(sword);

        Dungeon cave = new Dungeon("Goblin Cave", 1, 60, 5, 100);
        Dungeon castle = new Dungeon("Dark Castle", 5, 300, 20, 500);

        System.out.println("=== WEAPONS ===");
        System.out.println(sword);
        System.out.println(staff);
        System.out.println(blade);

        System.out.println("\n=== HEROES ===");
        System.out.println(arthur);
        System.out.println(merlin);
        System.out.println(rookie);

        System.out.println("\n=== DUNGEONS ===");
        System.out.println(cave);
        System.out.println(castle);

        System.out.println("\n=== COMPARISON ===");

        if (arthur.compareStrength(merlin) > 0) {
            System.out.println(arthur.getName() + " is stronger than " + merlin.getName());
        } else if (arthur.compareStrength(merlin) < 0) {
            System.out.println(merlin.getName() + " is stronger than " + arthur.getName());
        } else {
            System.out.println(arthur.getName() + " and " + merlin.getName() + " are equally strong");
        }

        if (sword.compareDamage(blade) < 0) {
            System.out.println(blade.getName() + " deals more damage than " + sword.getName());
        }

        if (castle.compareDifficulty(cave) > 0) {
            System.out.println(castle.getName() + " is harder than " + cave.getName());
        }

        System.out.println("\n=== DUNGEON RUNS ===");

        System.out.println("Can Rookie enter " + castle.getName() + "? " + castle.canEnter(rookie));
        System.out.println("Can Arthur enter " + castle.getName() + "? " + castle.canEnter(arthur));

        runDungeon(rookie, cave);
        runDungeon(arthur, castle);

        arthur.equipWeapon(blade);
        arthur.heal(arthur.getMaxHealth());
        System.out.println("\n" + arthur.getName() + " equipped " + blade.getName());
        runDungeon(arthur, castle);

        System.out.println("\n=== LEVEL UP ===");
        System.out.println("Before: " + merlin);
        merlin.levelUp();
        System.out.println("After:  " + merlin);
    }

    private static void runDungeon(Hero hero, Dungeon dungeon) {
        System.out.println("\n" + hero.getName() + " enters " + dungeon.getName() + "...");
        if (!dungeon.canEnter(hero)) {
            System.out.println("Level too low, can't enter.");
            return;
        }
        boolean won = dungeon.fight(hero);
        if (won) {
            System.out.println("Victory! Reward: " + dungeon.getReward() + " gold. HP left: " + hero.getHealth());
        } else {
            System.out.println("Defeat. " + hero.getName() + " has fallen.");
        }
    }
}