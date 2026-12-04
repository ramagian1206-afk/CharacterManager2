
package com.unpri.charactermanager.model;

public class Character {

    // Atribut private
    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor pertama
    public Character(String name, CharacterType type) {
        this(name, type, 1);
    }

    // Constructor kedua
    public Character(String name, CharacterType type, int level) {
        this.name = name;
        this.type = type;
        this.mana = 100;
        setLevel(level);
    }

    // Getter Name
    public String getName() {
        return name;
    }

    // Setter Name
    public void setName(String name) {
        this.name = name;
    }

    // Getter Type
    public CharacterType getType() {
        return type;
    }

    // Setter Type
    public void setType(CharacterType type) {
        this.type = type;
    }

    // Getter Level
    public int getLevel() {
        return level;
    }

    // Setter Level
    public void setLevel(int level) {

        if (level < 1) {
            throw new IllegalArgumentException(
                "Level tidak boleh kurang dari 1!"
            );
        }

        this.level = level;

        // HP dan Attack dihitung berdasarkan level
        this.hitPoints = 100 * level;
        this.attack = 20 * level;
    }

    // Getter HitPoints
    public int getHitPoints() {
        return hitPoints;
    }

    // Setter HitPoints
    public void setHitPoints(int hitPoints) {

        if (hitPoints < 0) {
            throw new IllegalArgumentException(
                "Hit Points tidak boleh negatif!"
            );
        }

        this.hitPoints = hitPoints;
    }

    // Getter Attack
    public int getAttack() {
        return attack;
    }

    // Setter Attack
    public void setAttack(int attack) {

        if (attack < 0) {
            throw new IllegalArgumentException(
                "Attack tidak boleh negatif!"
            );
        }

        this.attack = attack;
    }

    // Getter Mana
    public int getMana() {
        return mana;
    }

    // Setter Mana
    public void setMana(int mana) {

        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif!"
            );
        }

        this.mana = mana;
    }

    // Method Level Up
    public void levelUp() {
        setLevel(this.level + 1);
    }

    // Method untuk mengecek apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Method toString
    @Override
    public String toString() {
        return "Character {" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attack=" + attack +
                ", mana=" + mana +
                '}';
    }
}
