public class Main {
    public static void main(String[] args) {
        GameCharacter[] characters = {
                new GameCharacter("Warrior", 100, 100),
                new GameCharacter("Mage", 80, 80),
                new GameCharacter("Archer", 90, 90)
        };

        for (GameCharacter character : characters) {
            System.out.println(character);
        }
    }
}