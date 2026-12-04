
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private CharacterManager manager;
    private JPanel characterPanel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.3");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Judul
        JLabel titleLabel = new JLabel(
            "CHARACTER MANAGER",
            SwingConstants.CENTER
        );

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        // Panel daftar karakter
        characterPanel = new JPanel();

        characterPanel.setLayout(
            new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );

        JScrollPane scrollPane =
            new JScrollPane(characterPanel);

        // Statistik
        averageLabel = new JLabel(
            "", SwingConstants.CENTER
        );

        averageLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        // Tombol Level Up
        JButton levelUpButton =
            new JButton("Level Up Thor");

        levelUpButton.addActionListener(e -> {

            Character thor = manager.findByName("Thor");

            if (thor != null) {
                thor.levelUp();
                refreshData();

                JOptionPane.showMessageDialog(
                    this,
                    "Level Thor berhasil dinaikkan!"
                );
            }

        });

        // Panel bawah
        JPanel bottomPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );

        bottomPanel.add(averageLabel);
        bottomPanel.add(levelUpButton);

        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Menampilkan data pertama kali
        refreshData();

        setVisible(true);
    }

    // Memperbarui daftar karakter dan statistik
    public void refreshData() {

        characterPanel.removeAll();

        ArrayList<Character> characters =
            manager.getAllCharacters();

        // Loop untuk menampilkan data karakter
        for (Character character : characters) {

            JLabel characterLabel = new JLabel(
                character.getName()
                + " | Type: " + character.getType()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttack()
            );

            characterLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
            );

            characterLabel.setBorder(
                BorderFactory.createEmptyBorder(8, 5, 8, 5)
            );

            characterPanel.add(characterLabel);
        }

        // Memperbarui statistik rata-rata
        averageLabel.setText(
            "Rata-rata Level: "
            + String.format("%.2f", manager.getAverageLevel())
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}
