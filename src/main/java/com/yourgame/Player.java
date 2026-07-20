package com.yourgame;

/**
 * Purpose: Represents a player in the game with health, name, level and special ability. 
 *
 * @author  ITSC 1213
 * @version Mar 23, 2025
 */

public class Player extends Character implements Attacker{

    
    private int level;
    private String specialAbility;
    private int damage;

    public Player(String name, int health, int level, String specialAbility, int damage) {
        super(name, health);
        this.level = level;
        this.specialAbility = specialAbility;
        this.damage = damage;
    }

    

    public void setName(String name) {
        this.name = name;
    }

    

    public void setHealth(int health) {
        this.health = Math.max(0, health);
    }

    public int getLevel() {
        return level;
    }

    public int getDamage() {
        return damage;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String getSpecialAbility() {
        return specialAbility;
    }

    public void setSpecialAbility(String specialAbility) {
        this.specialAbility = specialAbility;
    }

    @Override
    public void display() {
        System.out.println("Player: " + name + ", Health: " + health + ", Level: " + level + ", Ability: " + specialAbility);
    }

    @Override
    public void attack(Character target) {
        target.setHealth(target.getHealth() - damage);
        System.out.println(target.getName() + " health: " + target.getHealth());
    }
    
}

    
     

          