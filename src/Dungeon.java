import java.util.Objects;
public class Dungeon {
    private String name;
    private int difficulty;
    private int monsterHealth;
    private int monsterAttack;
    private int rewardGold;

    public Dungeon() {
        this.name = "Empty cave";
        this.difficulty = 1;
        this.monsterHealth = 10;
        this.monsterAttack = 1;
        this.rewardGold = 0;
    }
    public Dungeon(String name, int difficulty, int monsterHealth, int monsterAttack, int rewardGold) {
        this.name = name;
        this.difficulty = difficulty;
        this.monsterHealth = monsterHealth;
        this.monsterAttack = monsterAttack;
        this.rewardGold = rewardGold;
    }
    public boolean canEnter(Hero hero) {
        return hero.getLevel() >=difficulty;
    }
    public boolean fight(Hero hero) {
        int currentMonsterHealth = monsterHealth;
        int rounds = 0;

        while(hero.isAlive() && currentMonsterHealth > 0 && rounds < 100) {
            currentMonsterHealth -= hero.attack();
            if(hero.getWeapon() != null) {
                hero.getWeapon().use();
            }
            if(currentMonsterHealth > 0) {
                hero.takeDamage(monsterAttack);
            }
            rounds++;
        }
        return (hero.isAlive() && currentMonsterHealth <= 0);
    }
    public int getReward() {
        return rewardGold;
    }
    public int compareDifficulty(Dungeon other) {
        return Integer.compare(this.difficulty, other.difficulty);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Dungeon other = (Dungeon) obj;
        return difficulty == other.difficulty && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, difficulty);
    }
    @Override
    public String toString() {
        return "Dungeon{name='" + name + "', difficulty=" + difficulty
                + ", monsterHealth=" + monsterHealth
                + ", monsterAttack=" + monsterAttack
                + ", rewardGold=" + rewardGold + "}";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public int getMonsterHealth() {
        return monsterHealth;
    }

    public void setMonsterHealth(int monsterHealth) {
        this.monsterHealth = monsterHealth;
    }

    public int getMonsterAttack() {
        return monsterAttack;
    }

    public void setMonsterAttack(int monsterAttack) {
        this.monsterAttack = monsterAttack;
    }

    public int getRewardGold() {
        return rewardGold;
    }

    public void setRewardGold(int rewardGold) {
        this.rewardGold = rewardGold;
    }
}
