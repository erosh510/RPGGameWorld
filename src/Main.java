import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        GameWorld world = new GameWorld("Eldoria");

        Weapon sword = new Weapon("Iron Sword", 15, "COMMON", 10);
        Weapon staff = new Weapon("Fire Staff", 25, "RARE", 8);
        Weapon blade = new Weapon("Dragon Blade", 40, "LEGENDARY", 12);
        Weapon axe = new Weapon("Battle Axe", 22, "RARE", 9);
        world.addWeapon(sword);
        world.addWeapon(staff);
        world.addWeapon(blade);
        world.addWeapon(axe);

        Hero arthur = new Warrior("Arthur", 5, 120, 10, 5);
        Hero merlin = new Mage("Merlin", 3, 80, 8, 30);
        Hero boris = new Warrior("Boris", 4, 140, 12, 3);
        Hero luna = new Mage("Luna", 6, 90, 9, 50);
        Hero rookie = new Warrior();
        rookie.setName("Rookie");

        arthur.equipWeapon(sword);
        merlin.equipWeapon(staff);
        boris.equipWeapon(axe);

        world.addHero(arthur);
        world.addHero(merlin);
        world.addHero(boris);
        world.addHero(luna);
        world.addHero(rookie);

        Dungeon cave = new Dungeon("Goblin Cave", 1, 60, 5, 100);
        Dungeon castle = new Dungeon("Dark Castle", 5, 300, 20, 500);
        Dungeon forest = new Dungeon("Haunted Forest", 3, 120, 12, 250);
        world.addDungeon(cave);
        world.addDungeon(castle);
        world.addDungeon(forest);

        System.out.println("=== DATA POOL ===");
        System.out.println(world);
        System.out.println("\nHeroes:");
        world.printHeroes();
        System.out.println("\nWeapons:");
        world.printWeapons();
        System.out.println("\nDungeons:");
        world.printDungeons();

        System.out.println("\n=== SEARCH ===");
        printSearch(world, "merlin");
        printSearch(world, "Gandalf");

        System.out.println("\n=== FILTER ===");
        System.out.println("Heroes with level 4 or higher:");
        printHeroList(world.filterHeroesByLevel(4));
        System.out.println("\nOnly mages:");
        printHeroList(world.filterHeroesByClass("Mage"));
        System.out.println("\nRARE weapons:");
        for (Weapon weapon : world.filterWeaponsByRarity("RARE")) {
            System.out.println(weapon);
        }
        System.out.println("\nDungeons Merlin can enter:");
        for (Dungeon dungeon : world.filterDungeonsForHero(merlin)) {
            System.out.println(dungeon);
        }

        System.out.println("\n=== SORT ===");
        System.out.println("Heroes by strength:");
        world.sortHeroesByStrength();
        world.printHeroes();
        System.out.println("\nHeroes by name:");
        world.sortHeroesByName();
        world.printHeroes();
        System.out.println("\nWeapons by damage:");
        world.sortWeaponsByDamage();
        world.printWeapons();
        System.out.println("\nDungeons by difficulty:");
        world.sortDungeonsByDifficulty();
        world.printDungeons();

        System.out.println("\n=== EQUALS AND HASHCODE ===");
        Weapon swordCopy = new Weapon("Iron Sword", 15, "COMMON", 10);
        System.out.println("sword == swordCopy: " + (sword == swordCopy));
        System.out.println("sword.equals(swordCopy): " + sword.equals(swordCopy));
        System.out.println("Same hashCode: " + (sword.hashCode() == swordCopy.hashCode()));
        System.out.println("sword.equals(blade): " + sword.equals(blade));
        System.out.println("Copy added to the world: " + world.addWeapon(swordCopy));

        System.out.println("\n=== POLYMORPHISM: DUNGEON RUNS ===");
        runDungeon(rookie, castle);
        runDungeon(rookie, cave);
        runDungeon(merlin, forest);
        runDungeon(arthur, castle);

        arthur.equipWeapon(blade);
        arthur.heal(arthur.getMaxHealth());
        System.out.println("\n" + arthur.getName() + " equipped " + blade.getName());
        runDungeon(arthur, castle);

        System.out.println("\n=== LEVEL UP ===");
        System.out.println("Before: " + luna);
        luna.levelUp();
        System.out.println("After:  " + luna);
    }

    private static void printSearch(GameWorld world, String name) {
        Hero found = world.findHero(name);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Hero " + name + " not found");
        }
    }

    private static void printHeroList(ArrayList<Hero> list) {
        for (Hero hero : list) {
            System.out.println(hero);
        }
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