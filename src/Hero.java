import java.util.Objects;

public abstract class Hero {
    private String name;
    private int level;
    private int health;
    private int maxHealth;
    private int baseAttack;
    private Weapon weapon;

    public Hero() {
        this.name = "Unnamed";
        this.level = 1;
        this.maxHealth = 100;
        this.health = 100;
        this.baseAttack = 5;
        this.weapon = null;
    }

    public Hero(String name, int level, int maxHealth, int baseAttack) {
        this.name = name;
        this.level = level;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.baseAttack = baseAttack;
        this.weapon = null;
    }

    public Hero(String name, int level, int maxHealth, int baseAttack, Weapon weapon) {
        this(name, level, maxHealth, baseAttack);
        this.weapon = weapon;
    }
    public abstract String getHeroClass();

    public abstract int attack();
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public void setBaseAttack(int baseAttack) {
        this.baseAttack = baseAttack;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public int getTotalAttack() {
        if (weapon != null && !weapon.isBroken()) {
            return baseAttack + weapon.getDamage();
        }
        return baseAttack;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void levelUp() {
        level++;
        maxHealth += 20;
        baseAttack += 2;
        health = maxHealth;
    }

    public int compareStrength(Hero other) {
        return Integer.compare(this.getTotalAttack(), other.getTotalAttack());
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Hero other = (Hero) obj;
        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    @Override
    public String toString() {
        return getHeroClass() + "{name='" + name + "', level=" + level
                + ", health=" + health + "/" + maxHealth
                + ", baseAttack=" + baseAttack
                + ", totalAttack=" + getTotalAttack()
                + ", weapon=" + (weapon == null ? "none" : weapon.getName()) + "}";
    }
}