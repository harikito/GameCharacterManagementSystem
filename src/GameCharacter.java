public class GameCharacter {
    private int characterId;
    private String characterName;
    private int health;
    private int maxHealth;
    private static int idGenerator = 1;

    public GameCharacter() {
        characterId = idGenerator++;
        characterName = "Unknown";
        health = 100;
        maxHealth = 100;
    }

    public GameCharacter(String characterName, int health, int maxHealth) {
        this();
        setCharacterName(characterName);
        if (maxHealth > 0) this.maxHealth = maxHealth;
        this.health = Math.min(100, this.maxHealth);
        if (health >= 0 && health <= this.maxHealth) this.health = health;
    }

    public int getCharacterId() { return characterId; }
    public String getCharacterName() { return characterName; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }

    public void setCharacterName(String value) {
        if (value != null && !value.trim().isEmpty()) {
            this.characterName = value;
        }
    }

    public void setMaxHealth(int value) {
        if (value > 0 && value >= health) {
            maxHealth = value;
        }
    }
    private boolean isValidAmount(int amount) {
        return amount > 0;
    }

    public boolean heal(int amount){
        if (health == 0 || !isValidAmount(amount)
        || amount > maxHealth - health){
            return false;
        }
        health += amount;
        return true;
    }

    public boolean takeDamage(int amount){
        if (health == 0 || !isValidAmount(amount)) {return false;}
        health = Math.max(0, health-amount);
        return true;
    }

    @Override
    public String toString() {
        return "GameCharacter{" +
                "characterId=" + characterId +
                ", characterName='" + characterName + '\'' +
                ", health=" + health +
                ", maxHealth=" + maxHealth +
                '}';
    }
}