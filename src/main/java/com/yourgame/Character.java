package com.yourgame;

/**
 * TODO Write a one-sentence summary of your class here.
 * TODO Follow it with additional details about its purpose, what abstraction
 * it represents, and how to use it.
 *
 * @author  TODO Your Name
 * @version Apr 02, 2026
 */
public abstract class Character {
     String name;
     int health;

    public Character(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public abstract void display();

    @Override
    public String toString() {
        return "Name: " + name + ", Health: " + health;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Character))
            return false;
        Character c = (Character) other;
        return this.name.equals(c.name);

    }
    
    public void setHealth(int health) {
        this.health = health;
    }
}
