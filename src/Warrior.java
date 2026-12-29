public class Warrior extends Hero {
    private int armor;

    public Warrior() {
        super();
        this.armor = 1;
    }

    public Warrior(String name, int level, int maxHealth, int baseAttack, int armor) {
        super(name, level, maxHealth, baseAttack);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    @Override
    public String getHeroClass() {
        return "Warrior";
    }

    @Override
    public int attack() {
        return getTotalAttack();
    }

    @Override
    public void takeDamage(int damage) {
        int realDamage = damage - armor;
        if (realDamage < 1) {
            realDamage = 1;
        }
        super.takeDamage(realDamage);
    }

    @Override
    public void levelUp() {
        super.levelUp();
        armor++;
    }

    @Override
    public String toString() {
        return super.toString() + " armor=" + armor;
    }
}
