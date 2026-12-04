
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private CharacterManager manager;

    private JPanel characterGrid;

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel strongestLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // PANEL UTAMA
        JPanel mainPanel = new JPanel(
            new BorderLayout(12, 12)
        );

        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.MAIN_BORDER);

        // =================================
        // NORTH: HEADER DAN STATISTIK
        // =================================

        JPanel headerPanel = new JPanel(
            new BorderLayout(5, 10)
        );

        headerPanel.setBackground(AppTheme.BACKGROUND);

        JLabel titleLabel = new JLabel(
            "CHARACTER MANAGER",
            SwingConstants.CENTER
        );

        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_COLOR);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(AppTheme.BACKGROUND);

        // Panel statistik tambahan GridLayout 2x2
        JPanel statsPanel = new JPanel(
            new GridLayout(2, 2, 8, 5)
        );

        statsPanel.setBackground(AppTheme.BACKGROUND);

        totalLabel = new JLabel();
        averageLabel = new JLabel();
        strongestLabel = new JLabel();

        totalLabel.setFont(AppTheme.BOLD_FONT);
        averageLabel.setFont(AppTheme.BOLD_FONT);
        strongestLabel.setFont(AppTheme.BOLD_FONT);

        totalLabel.setForeground(AppTheme.TEXT_COLOR);
        averageLabel.setForeground(AppTheme.TEXT_COLOR);
        strongestLabel.setForeground(AppTheme.TEXT_COLOR);

        JButton levelUpButton =
            new JButton("Level Up Thor");

        levelUpButton.setFont(AppTheme.BOLD_FONT);
        levelUpButton.setBackground(AppTheme.MAGE_COLOR);
        levelUpButton.setForeground(AppTheme.TEXT_COLOR);
        levelUpButton.setFocusPainted(false);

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

        statsPanel.add(totalLabel);
        statsPanel.add(averageLabel);
        statsPanel.add(strongestLabel);
        statsPanel.add(levelUpButton);

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(statsPanel, BorderLayout.SOUTH);

        // =================================
        // CENTER: DAFTAR KARAKTER
        // =================================

        characterGrid = new JPanel(
            new GridLayout(0, 1, 8, 8)
        );

        characterGrid.setBackground(AppTheme.BACKGROUND);

        // Panel pembungkus daftar karakter
        JPanel characterWrapper = new JPanel(
            new BorderLayout()
        );

        characterWrapper.setBackground(AppTheme.BACKGROUND);

        // Grid diletakkan di NORTH pembungkus
        characterWrapper.add(
            characterGrid,
            BorderLayout.NORTH
        );

        JScrollPane scrollPane =
            new JScrollPane(characterWrapper);

        scrollPane.setPreferredSize(
            new Dimension(620, 360)
        );

        scrollPane.setBorder(AppTheme.CARD_BORDER);

        scrollPane.getViewport().setBackground(
            AppTheme.BACKGROUND
        );

        // =================================
        // EAST: LEGENDA ROLE
        // =================================

        JPanel legendPanel = new JPanel();

        legendPanel.setLayout(
            new BoxLayout(
                legendPanel,
                BoxLayout.Y_AXIS
            )
        );

        legendPanel.setBackground(
            AppTheme.LEGEND_BACKGROUND
        );

        legendPanel.setBorder(AppTheme.LEGEND_BORDER);

        JLabel legendTitle = new JLabel("LEGENDA ROLE");

        legendTitle.setFont(AppTheme.BOLD_FONT);
        legendTitle.setForeground(AppTheme.TEXT_COLOR);
        legendTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        legendPanel.add(legendTitle);
        legendPanel.add(Box.createVerticalStrut(12));

        // Legenda dibuat otomatis dari enum
        for (CharacterType type : CharacterType.values()) {

            JLabel roleLabel = new JLabel(type.toString());

            roleLabel.setFont(AppTheme.NORMAL_FONT);
            roleLabel.setForeground(AppTheme.TEXT_COLOR);
            roleLabel.setBackground(AppTheme.colorFor(type));
            roleLabel.setOpaque(true);
            roleLabel.setBorder(AppTheme.CARD_BORDER);
            roleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            legendPanel.add(roleLabel);
            legendPanel.add(Box.createVerticalStrut(10));
        }

        legendPanel.add(Box.createVerticalGlue());

        // =================================
        // SOUTH: STATUS BAR
        // =================================

        JPanel statusPanel = new JPanel(
            new BorderLayout()
        );

        statusPanel.setBackground(
            AppTheme.STATUS_BACKGROUND
        );

        statusPanel.setBorder(AppTheme.STATUS_BORDER);

        statusLabel = new JLabel(
            "Aplikasi siap digunakan"
        );

        statusLabel.setFont(AppTheme.STATUS_FONT);
        statusLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel versionLabel = new JLabel("v0.5");

        versionLabel.setFont(AppTheme.BOLD_FONT);
        versionLabel.setForeground(AppTheme.TEXT_COLOR);

        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(versionLabel, BorderLayout.EAST);

        // =================================
        // MENYUSUN LAYOUT UTAMA
        // =================================

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(legendPanel, BorderLayout.EAST);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel);

        refreshData();

        pack();

        setMinimumSize(new Dimension(760, 520));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // =================================
    // REFRESH DATA
    // =================================

    public void refreshData() {

        characterGrid.removeAll();

        ArrayList<Character> characters =
            manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel(
                new BorderLayout()
            );

            card.setBackground(
                AppTheme.colorFor(character.getType())
            );

            card.setBorder(AppTheme.CARD_BORDER);
            card.setOpaque(true);

            JLabel characterLabel = new JLabel(
                character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
                + " | HP: " + character.getHitPoints()
                + " | Attack: " + character.getAttack()
                + " | Mana: " + character.getMana()
            );

            characterLabel.setFont(AppTheme.NORMAL_FONT);
            characterLabel.setForeground(AppTheme.TEXT_COLOR);

            // Level 5 atau lebih menggunakan warna emas
            if (character.getLevel()
                >= AppTheme.LEVEL_GOLD_THRESHOLD) {

                characterLabel.setFont(AppTheme.GOLD_FONT);
                characterLabel.setForeground(AppTheme.GOLD);
            }

            characterLabel.setToolTipText(
                "Nama: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
            );

            card.add(characterLabel, BorderLayout.CENTER);

            // Kartu masuk ke panel grid
            characterGrid.add(card);
        }

        // Memperbarui statistik
        totalLabel.setText(
            "Total Karakter: " + manager.getTotalCharacters()
        );

        averageLabel.setText(
            "Rata-rata Level: "
            + String.format("%.2f", manager.getAverageLevel())
        );

        Character strongest = manager.findStrongest();

        if (strongest != null) {

            strongestLabel.setText(
                "Terkuat: " + strongest.getName()
                + " (" + strongest.getAttack() + ")"
            );

        } else {

            strongestLabel.setText("Terkuat: -");
        }

        statusLabel.setText(
            "Aplikasi siap | Total: "
            + manager.getTotalCharacters()
            + " karakter"
        );

        // Memperbarui layout dan tampilan
        characterGrid.revalidate();
        characterGrid.repaint();
    }
}
