public class Mage extends Hero {
    private int mana;

    public Mage() {
        super();
        this.mana = 20;
    }

    public Mage(String name, int level, int maxHealth, int baseAttack, int mana) {
        super(name, level, maxHealth, baseAttack);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    @Override
    public String getHeroClass() {
        return "Mage";
    }

    @Override
    public int attack() {
        if (mana >= 10) {
            mana -= 10;
            return getTotalAttack() + 20;
        }
        return getTotalAttack();
    }

    @Override
    public void levelUp() {
        super.levelUp();
        mana += 10;
    }

    @Override
    public String toString() {
        return super.toString() + " mana=" + mana;
    }
}
