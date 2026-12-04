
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

        setTitle("Character Manager v0.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel mainPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.MAIN_BORDER);

        // Judul aplikasi
        JLabel titleLabel = new JLabel(
            "CHARACTER MANAGER",
            SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_COLOR);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(AppTheme.BACKGROUND);

        // Panel daftar karakter
        characterPanel = new JPanel();

        characterPanel.setLayout(
            new BoxLayout(
                characterPanel,
                BoxLayout.Y_AXIS
            )
        );

        characterPanel.setBackground(AppTheme.BACKGROUND);

        JScrollPane scrollPane =
            new JScrollPane(characterPanel);

        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(
            AppTheme.BACKGROUND
        );

        // Statistik rata-rata level
        averageLabel = new JLabel(
            "",
            SwingConstants.CENTER
        );

        averageLabel.setFont(AppTheme.BOLD_FONT);
        averageLabel.setForeground(AppTheme.TEXT_COLOR);
        averageLabel.setBackground(AppTheme.BACKGROUND);
        averageLabel.setOpaque(true);

        // Tombol Level Up
        JButton levelUpButton =
            new JButton("Level Up Thor");

        levelUpButton.setFont(AppTheme.BOLD_FONT);
        levelUpButton.setBackground(AppTheme.MAGE_COLOR);
        levelUpButton.setForeground(AppTheme.TEXT_COLOR);
        levelUpButton.setFocusPainted(false);

        levelUpButton.addActionListener(e -> {

            Character thor =
                manager.findByName("Thor");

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

        bottomPanel.setBackground(AppTheme.BACKGROUND);

        bottomPanel.add(averageLabel);
        bottomPanel.add(levelUpButton);

        // Memasukkan komponen
        mainPanel.add(
            titleLabel,
            BorderLayout.NORTH
        );

        mainPanel.add(
            scrollPane,
            BorderLayout.CENTER
        );

        mainPanel.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        add(mainPanel);

        // Menampilkan data
        refreshData();

        // Mengatur ukuran berdasarkan komponen
        pack();

        setMinimumSize(new Dimension(600, 450));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Memperbarui data karakter
    public void refreshData() {

        characterPanel.removeAll();

        ArrayList<Character> characters =
            manager.getAllCharacters();

        for (Character character : characters) {

            // Panel kartu karakter
            JPanel card = new JPanel(
                new BorderLayout()
            );

            card.setBackground(
                AppTheme.colorFor(character.getType())
            );

            card.setBorder(AppTheme.CARD_BORDER);

            // Penting agar warna background tampil
            card.setOpaque(true);

            // Label nama dan informasi
            JLabel characterLabel = new JLabel(
                character.getName()
                + " | Type: " + character.getType()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttack()
                + " | Mana: " + character.getMana()
            );

            // Font default
            characterLabel.setFont(AppTheme.NORMAL_FONT);
            characterLabel.setForeground(AppTheme.TEXT_COLOR);

            // Mini-Challenge:
            // Level minimal 5 menggunakan warna emas
            // dan teks tebal
            if (character.getLevel() >=
                AppTheme.LEVEL_GOLD_THRESHOLD) {

                characterLabel.setFont(AppTheme.GOLD_FONT);
                characterLabel.setForeground(AppTheme.GOLD);
            }

            // Properti tambahan 1:
            // Tooltip berisi detail karakter
            characterLabel.setToolTipText(
                "Nama: " + character.getName()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttack()
                + " | Mana: " + character.getMana()
            );

            // Properti tambahan 2:
            // Karakter level 1 dibuat nonaktif
            if (character.getLevel() == 1) {
                characterLabel.setEnabled(false);
            }

            card.add(
                characterLabel,
                BorderLayout.CENTER
            );

            characterPanel.add(card);

            // Jarak antar kartu
            characterPanel.add(
                Box.createVerticalStrut(8)
            );
        }

        // Memperbarui statistik
        averageLabel.setText(
            "Rata-rata Level: "
            + String.format(
                "%.2f",
                manager.getAverageLevel()
            )
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}