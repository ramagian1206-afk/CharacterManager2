
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       CHARACTER MANAGER");
        System.out.println("====================================");

        // Membuat 3 karakter menggunakan constructor
        Character character1 = new Character(
            "Arthur", CharacterType.WARRIOR
        );

        Character character2 = new Character(
            "Merlin", CharacterType.MAGE, 2
        );

        Character character3 = new Character(
            "Robin", CharacterType.ARCHER
        );

        // Menampilkan 3 karakter
        System.out.println("\n=== DATA KARAKTER ===");

        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        // Demo Level Up
        System.out.println("\n=== DEMO LEVEL UP ===");

        System.out.println("Sebelum Level Up:");
        System.out.println(character1);

        character1.levelUp();

        System.out.println("\nSetelah Level Up:");
        System.out.println(character1);

        // Mini Challenge: membuat karakter baru
        System.out.println("\n=== MINI CHALLENGE ===");

        Character character4 = new Character(
            "Gandalf", CharacterType.MAGE, 3
        );

        // Mengatur mana karakter
        character4.setMana(150);

        // Mengecek apakah karakter masih hidup
        System.out.println("Karakter Baru:");
        System.out.println(character4);

        System.out.println(
            "Mana Gandalf: " + character4.getMana()
        );

        System.out.println(
            "Apakah Gandalf masih hidup? "
            + character4.isAlive()
        );

        System.out.println("\n====================================");
        System.out.println("       PROGRAM SELESAI");
        System.out.println("====================================");
    }
}
