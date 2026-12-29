import java.util.ArrayList;

public class GameWorld {
    private String name;
    private ArrayList<Hero> heroes;
    private ArrayList<Weapon> weapons;
    private ArrayList<Dungeon> dungeons;

    public GameWorld(String name) {
        this.name = name;
        this.heroes = new ArrayList<>();
        this.weapons = new ArrayList<>();
        this.dungeons = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ADD
    public boolean addHero(Hero hero) {
        if (heroes.contains(hero)) {
            return false;
        }
        heroes.add(hero);
        return true;
    }

    public boolean addWeapon(Weapon weapon) {
        if (weapons.contains(weapon)) {
            return false;
        }
        weapons.add(weapon);
        return true;
    }

    public boolean addDungeon(Dungeon dungeon) {
        if (dungeons.contains(dungeon)) {
            return false;
        }
        dungeons.add(dungeon);
        return true;
    }

    // SEARCH
    public Hero findHero(String name) {
        for (Hero hero : heroes) {
            if (hero.getName().equalsIgnoreCase(name)) {
                return hero;
            }
        }
        return null;
    }

    public Weapon findWeapon(String name) {
        for (Weapon weapon : weapons) {
            if (weapon.getName().equalsIgnoreCase(name)) {
                return weapon;
            }
        }
        return null;
    }

    public Dungeon findDungeon(String name) {
        for (Dungeon dungeon : dungeons) {
            if (dungeon.getName().equalsIgnoreCase(name)) {
                return dungeon;
            }
        }
        return null;
    }

    // FILTER
    public ArrayList<Hero> filterHeroesByLevel(int minLevel) {
        ArrayList<Hero> result = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.getLevel() >= minLevel) {
                result.add(hero);
            }
        }
        return result;
    }

    public ArrayList<Hero> filterHeroesByClass(String heroClass) {
        ArrayList<Hero> result = new ArrayList<>();
        for (Hero hero : heroes) {
            if (hero.getHeroClass().equalsIgnoreCase(heroClass)) {
                result.add(hero);
            }
        }
        return result;
    }

    public ArrayList<Weapon> filterWeaponsByRarity(String rarity) {
        ArrayList<Weapon> result = new ArrayList<>();
        for (Weapon weapon : weapons) {
            if (weapon.getRarity().equalsIgnoreCase(rarity)) {
                result.add(weapon);
            }
        }
        return result;
    }

    public ArrayList<Dungeon> filterDungeonsForHero(Hero hero) {
        ArrayList<Dungeon> result = new ArrayList<>();
        for (Dungeon dungeon : dungeons) {
            if (dungeon.canEnter(hero)) {
                result.add(dungeon);
            }
        }
        return result;
    }

    // SORT (bubble sort)
    public void sortHeroesByStrength() {
        for (int i = 0; i < heroes.size() - 1; i++) {
            for (int j = 0; j < heroes.size() - 1 - i; j++) {
                Hero first = heroes.get(j);
                Hero second = heroes.get(j + 1);
                if (first.compareStrength(second) < 0) {
                    heroes.set(j, second);
                    heroes.set(j + 1, first);
                }
            }
        }
    }

    public void sortHeroesByName() {
        for (int i = 0; i < heroes.size() - 1; i++) {
            for (int j = 0; j < heroes.size() - 1 - i; j++) {
                Hero first = heroes.get(j);
                Hero second = heroes.get(j + 1);
                if (first.getName().compareTo(second.getName()) > 0) {
                    heroes.set(j, second);
                    heroes.set(j + 1, first);
                }
            }
        }
    }

    public void sortWeaponsByDamage() {
        for (int i = 0; i < weapons.size() - 1; i++) {
            for (int j = 0; j < weapons.size() - 1 - i; j++) {
                Weapon first = weapons.get(j);
                Weapon second = weapons.get(j + 1);
                if (first.compareDamage(second) < 0) {
                    weapons.set(j, second);
                    weapons.set(j + 1, first);
                }
            }
        }
    }

    public void sortDungeonsByDifficulty() {
        for (int i = 0; i < dungeons.size() - 1; i++) {
            for (int j = 0; j < dungeons.size() - 1 - i; j++) {
                Dungeon first = dungeons.get(j);
                Dungeon second = dungeons.get(j + 1);
                if (first.compareDifficulty(second) > 0) {
                    dungeons.set(j, second);
                    dungeons.set(j + 1, first);
                }
            }
        }
    }

    // PRINT
    public void printHeroes() {
        for (Hero hero : heroes) {
            System.out.println(hero);
        }
    }

    public void printWeapons() {
        for (Weapon weapon : weapons) {
            System.out.println(weapon);
        }
    }

    public void printDungeons() {
        for (Dungeon dungeon : dungeons) {
            System.out.println(dungeon);
        }
    }

    @Override
    public String toString() {
        return "GameWorld{name='" + name + "', heroes=" + heroes.size()
                + ", weapons=" + weapons.size()
                + ", dungeons=" + dungeons.size() + "}";
    }
}
