
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       CHARACTER MANAGER TP5");
        System.out.println("====================================");

        // Membuat CharacterManager
        CharacterManager manager = new CharacterManager();

        // Membuat karakter
        Character character1 = new Character(
            "Arthur", CharacterType.WARRIOR, 2
        );

        Character character2 = new Character(
            "Merlin", CharacterType.MAGE, 3
        );

        Character character3 = new Character(
            "Robin", CharacterType.ARCHER, 1
        );

        Character character4 = new Character(
            "Luna", CharacterType.HEALER, 4
        );

        // =================================
        // 1. ADD CHARACTER
        // =================================

        System.out.println("\n=== ADD CHARACTER ===");

        manager.addCharacter(character1);
        manager.addCharacter(character2);
        manager.addCharacter(character3);
        manager.addCharacter(character4);

        // =================================
        // 2. DUPLICATE CHARACTER
        // =================================

        System.out.println("\n=== DUPLICATE CHECK ===");

        Character duplicate = new Character(
            "ARTHUR", CharacterType.WARRIOR, 5
        );

        boolean duplicateResult =
            manager.addCharacter(duplicate);

        System.out.println(
            "Apakah karakter duplikat ditambahkan? "
            + duplicateResult
        );

        // =================================
        // 3. FIND CHARACTER
        // =================================

        System.out.println("\n=== FIND CHARACTER ===");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Karakter ditemukan:");
            System.out.println(found);
        } else {
            System.out.println("Karakter tidak ditemukan!");
        }

        // =================================
        // 4. GET ALL CHARACTERS
        // =================================

        System.out.println("\n=== ALL CHARACTERS ===");

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        System.out.println(
            "Total karakter: " +
            manager.getTotalCharacters()
        );

        // =================================
        // 5. GET AVERAGE LEVEL
        // =================================

        System.out.println("\n=== AVERAGE LEVEL ===");

        System.out.println(
            "Rata-rata level: " +
            manager.getAverageLevel()
        );

        // =================================
        // 6. FIND BY TYPE
        // =================================

        System.out.println("\n=== FIND BY TYPE ===");

        ArrayList<Character> mageCharacters =
            manager.findByType(CharacterType.MAGE);

        System.out.println("Daftar karakter Mage:");

        for (Character character : mageCharacters) {
            System.out.println(character);
        }

        // =================================
        // 7. FIND STRONGEST
        // =================================

        System.out.println("\n=== STRONGEST CHARACTER ===");

        Character strongest = manager.findStrongest();

        if (strongest != null) {
            System.out.println(
                "Karakter terkuat: " + strongest.getName()
            );

            System.out.println(
                "Attack tertinggi: " + strongest.getAttack()
            );
        }

        // =================================
        // 8. EXPERIMENT GET ALL CHARACTERS
        // =================================

        System.out.println("\n=== ARRAYLIST COPY EXPERIMENT ===");

        ArrayList<Character> copy =
            manager.getAllCharacters();

        copy.clear();

        System.out.println(
            "Jumlah karakter di salinan setelah clear: "
            + copy.size()
        );

        System.out.println(
            "Jumlah karakter asli di manager: "
            + manager.getTotalCharacters()
        );

        // =================================
        // 9. OBJECT REFERENCE EXPERIMENT
        // =================================

        System.out.println("\n=== OBJECT REFERENCE ===");

        Character a = new Character(
            "Reference Test", CharacterType.WARRIOR
        );

        Character b = a;

        b.setLevel(8);

        System.out.println(
            "Level objek a: " + a.getLevel()
        );

        System.out.println(
            "Apakah a == b? " + (a == b)
        );

        // =================================
        // 10. STATIC COUNTER
        // =================================

        System.out.println("\n=== STATIC COUNTER ===");

        System.out.println(
            "Total objek Character yang dibuat: "
            + Character.getTotalCharacterCreated()
        );

        // =================================
        // 11. REMOVE CHARACTER
        // =================================

        System.out.println("\n=== REMOVE CHARACTER ===");

        manager.removeCharacter("Robin");

        System.out.println(
            "Total karakter setelah penghapusan: "
            + manager.getTotalCharacters()
        );

        // =================================
        // 12. EMPTY MANAGER TEST
        // =================================

        System.out.println("\n=== EMPTY MANAGER TEST ===");

        CharacterManager emptyManager =
            new CharacterManager();

        System.out.println(
            "Rata-rata level saat kosong: "
            + emptyManager.getAverageLevel()
        );

        System.out.println(
            "Karakter terkuat saat kosong: "
            + emptyManager.findStrongest()
        );

        System.out.println("\n====================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("====================================");
    }
}