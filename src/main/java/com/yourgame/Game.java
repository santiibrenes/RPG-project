package com.yourgame;

/**
 * TODO Write a one-sentence summary of your class here.
 * TODO Follow it with additional details about its purpose, what abstraction
 * it represents, and how to use it.
 *
 * @author  TODO Your Name
 * @version Jul 18, 2026
 */
import java.util.*;


public class Game {
    public static void main(String[] args) {
        System.out.println("Welcome, hero! Enter your name: ");
        Scanner scnr = new Scanner(System.in);
        String name = scnr.nextLine();
        System.out.println("Pleasure to meet you, " + name + "!");

        Player player1 = new Player(name, 50, 1, "sword", 10);
        System.out.println(player1);
        
        boolean running = true;

        while (player1.getHealth() > 0 && running) {
            Monster enemy = spawnEnemy();
            System.out.println(enemy);

            while (player1.getHealth() > 0 && enemy.getHealth() > 0) {
                System.out.println("Your health: " + player1.getHealth() + " | Enemy health: " + enemy.getHealth());
                System.out.println("Choose your next action: ");
                System.out.println("1. Attack");
                System.out.println("2. Flee");
                int choice = scnr.nextInt();

                if (choice == 1) {
                    player1.attack(enemy);
                } else if (choice == 2) {
                    System.out.println("You fled");
                    running = false;
                    break;
                } else {
                    System.out.println("Invalid choice. Select 1 or 2");
                }

                if (enemy.getHealth() > 0) {
                    enemy.attack(player1);
                }
            }

            if (player1.getHealth() <= 0) {
                System.out.println("Game over. You lose...");
            } else if (enemy.getHealth() <= 0) {
                System.out.println("Congratulations! You defeated: " + enemy.getName());
                player1.setLevel(player1.getLevel() + 1);
                player1.setDamage(player1.getDamage() + 5);
                System.out.println("You've leveled up! these are your new stats: ");
                System.out.println("Level: " + player1.getLevel() + " | Damage: " + player1.getDamage());
            }
        }
    }

    public static Monster spawnEnemy() {
        ArrayList<Monster> randEnemies = new ArrayList<>();

        Monster Demon = new Monster("Demon", 25, "Enemy", 15);
        Monster Goblin = new Monster("Goblin", 15, "Enemy", 5);
        Monster Dragon = new Monster("Dragon", 35, "Enemy", 20);

        randEnemies.add(Demon);
        randEnemies.add(Goblin);
        randEnemies.add(Dragon);

        Random rand = new Random();
        return randEnemies.get(rand.nextInt(randEnemies.size()));
    }
}
