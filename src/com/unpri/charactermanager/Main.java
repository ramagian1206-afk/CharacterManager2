
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Membuat CharacterManager
        CharacterManager manager = new CharacterManager();

        // Membuat karakter pertama
        Character character1 = new Character(
            "Arthur", CharacterType.WARRIOR, 5
        );

        // Membuat karakter kedua
        Character character2 = new Character(
            "Merlin", CharacterType.MAGE, 8
        );

        // Membuat karakter ketiga
        Character character3 = new Character(
            "Robin", CharacterType.ARCHER, 3
        );

        // Membuat karakter keempat
        Character character4 = new Character(
            "Luna", CharacterType.HEALER, 4
        );

        // Karakter tambahan pertama
        Character character5 = new Character(
            "Thor", CharacterType.WARRIOR, 7
        );

        // Karakter tambahan kedua
        Character character6 = new Character(
            "Elena", CharacterType.MAGE, 6
        );

        // Menambahkan semua karakter ke manager
        manager.addCharacter(character1);
        manager.addCharacter(character2);
        manager.addCharacter(character3);
        manager.addCharacter(character4);
        manager.addCharacter(character5);
        manager.addCharacter(character6);

        // Menjalankan GUI melalui Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            new MainWindow(manager);

        });
    }
}
