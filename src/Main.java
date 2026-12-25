import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameCharacter first = new GameCharacter();
        first.setCharacterName("Warrior");
        first.setMaxHealth(150);

        GameCharacter[] characters = {
                first,
                new GameCharacter("Mage", 60, 100),
                new GameCharacter("Archer", 90, 90)
        };

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;

            do {
                System.out.println("\n1. Display all characters");
                System.out.println("2. Heal");
                System.out.println("3. Take damage");
                System.out.println("4. Check health");
                System.out.println("5. Change maximum health");
                System.out.println("0. Exit");

                choice = readInt(scanner, "Choose an option: ");

                if (choice == 0) {
                    System.out.println("Program finished.");
                    continue;
                }

                if (choice == 1) {
                    for (GameCharacter character : characters) {
                        System.out.println(character);
                    }
                    continue;
                }

                if (choice < 2 || choice > 5) {
                    System.out.println("Invalid option.");
                    continue;
                }

                int id = readInt(scanner, "Enter character ID: ");
                GameCharacter selected = null;

                for (GameCharacter character : characters) {
                    if (character.getCharacterId() == id) {
                        selected = character;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Character not found.");
                    continue;
                }

                switch (choice) {
                    case 2: {
                        int amount = readInt(
                                scanner, "Enter healing amount: "
                        );

                        if (selected.heal(amount)) {
                            System.out.println("Healing successful.");
                        } else {
                            System.out.println("Healing rejected.");
                        }
                        break;
                    }

                    case 3: {
                        int amount = readInt(
                                scanner, "Enter damage amount: "
                        );

                        if (selected.takeDamage(amount)) {
                            System.out.println("Damage applied.");
                        } else {
                            System.out.println("Damage rejected.");
                        }
                        break;
                    }

                    case 4: {
                        System.out.println(
                                "Health: " + selected.getHealth()
                                        + "/" + selected.getMaxHealth()
                        );
                        break;
                    }

                    case 5: {
                        int limit = readInt(
                                scanner, "Enter new maximum health: "
                        );

                        selected.setMaxHealth(limit);

                        if (selected.getMaxHealth() == limit) {
                            System.out.println("Maximum health set.");
                        } else {
                            System.out.println("Change rejected.");
                        }
                        break;
                    }
                }
            } while (choice != 0);
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);

        while (!scanner.hasNextInt()) {
            System.out.println("Error: enter an integer.");
            scanner.next();
            System.out.print(prompt);
        }

        return scanner.nextInt();
    }
}