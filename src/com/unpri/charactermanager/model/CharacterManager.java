package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private ArrayList<Character> characters;

    private static final int MAX_CHARACTERS = 20;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

    // Memeriksa nama karakter yang sudah digunakan
    public boolean isNameTaken(String name) {

        if (name == null) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // Menambahkan karakter
    public boolean addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                "Character tidak boleh null!"
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                "Nama karakter sudah digunakan!"
            );
        }

        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                "Maksimal hanya boleh memiliki 20 karakter!"
            );
        }

        characters.add(character);

        System.out.println(
            "Karakter " + character.getName() +
            " berhasil ditambahkan!"
        );

        return true;
    }

    public Character findByName(String name) {

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }

        return null;
    }

    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character != null) {
            characters.remove(character);
            return true;
        }

        return false;
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }

    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {
            if (character.getAttack() > strongest.getAttack()) {
                strongest = character;
            }
        }

        return strongest;
    }
}