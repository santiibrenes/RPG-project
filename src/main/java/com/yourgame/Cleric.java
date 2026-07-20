package com.yourgame;

/**
 * TODO Write a one-sentence summary of your class here.
 * TODO Follow it with additional details about its purpose, what abstraction
 * it represents, and how to use it.
 *
 * @author  TODO Your Name
 * @version Apr 03, 2026
 */
public class Cleric extends Character implements Healer, Attacker {
    private int healingPower;
    private int damage;

    public Cleric(String name, int health, int healingPower, int damage) {
        super(name, health);
        this.healingPower = healingPower;
        this.damage = damage;
    }
    
    public int getHealingPower() {
        return healingPower;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void attack(Character target) {
        target.setHealth(target.getHealth() - 10);
        System.out.println("Target New Health: " + target.getHealth());
    }

    @Override
    public void heal(Character target) {
        target.setHealth(target.getHealth() + 10);
        System.out.println("Target New Health: " + target.getHealth());
    }

    @Override
    public void display() {
        System.out.println(
                "Name: " + name + " Health: " + health + " healingPower: " + healingPower + " Damage: " + damage);
    }

}
