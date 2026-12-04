
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Membuat CharacterManager
        CharacterManager manager =
            new CharacterManager();

        // Membuat 6 karakter
        Character character1 = new Character(
            "Arthur", CharacterType.WARRIOR, 5
        );

        Character character2 = new Character(
            "Merlin", CharacterType.MAGE, 8
        );

        Character character3 = new Character(
            "Robin", CharacterType.ARCHER, 3
        );

        Character character4 = new Character(
            "Luna", CharacterType.HEALER, 4
        );

        Character character5 = new Character(
            "Thor", CharacterType.WARRIOR, 7
        );

        Character character6 = new Character(
            "Elena", CharacterType.MAGE, 1
        );

        // Menambahkan karakter ke CharacterManager
        manager.addCharacter(character1);
        manager.addCharacter(character2);
        manager.addCharacter(character3);
        manager.addCharacter(character4);
        manager.addCharacter(character5);
        manager.addCharacter(character6);

        // Menjalankan GUI menggunakan SwingUtilities
        SwingUtilities.invokeLater(() -> {

            new MainWindow(manager);

        });
    }
}
