public class Weapon {
    private String name;
    private int damage;
    private String rarity;
    private int durability;

    public Weapon() {
        this.name = "Unknown";
        this.damage = 0;
        this.rarity = "COMMON";
        this.durability = 0;
    }

    public Weapon(String name, int damage, String rarity, int durability) {
        this.name = name;
        this.damage = damage;
        this.rarity = rarity;
        this.durability = durability;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String getRarity() {
        return rarity;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    public int getDurability() {
        return durability;
    }

    public void setDurability(int durability) {
        this.durability = durability;
    }

    public void use() {
        if (durability > 0) {
            durability--;
        }
    }

    public boolean isBroken() {
        return durability <= 0;
    }

    public void repair(int amount) {
        durability += amount;
    }

    public int compareDamage(Weapon other) {
        return Integer.compare(this.damage, other.damage);
    }

    @Override
    public String toString() {
        return "Weapon{name='" + name + "', damage=" + damage
                + ", rarity=" + rarity + ", durability=" + durability + "}";
    }
}