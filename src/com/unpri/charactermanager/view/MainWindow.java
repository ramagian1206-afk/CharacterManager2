package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private CharacterManager manager;

    private JPanel characterPanel;

    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager v0.6");
        setSize(1100, 950);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Panel form bagian atas
        CharacterFormPanel formPanel =
            new CharacterFormPanel(manager, this::refreshList);

        add(formPanel, BorderLayout.NORTH);

        // Panel daftar karakter
        characterPanel = new JPanel();

        characterPanel.setLayout(
            new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );

        characterPanel.setBackground(
            new Color(238, 242, 250)
        );

        characterPanel.setBorder(
            new EmptyBorder(15, 20, 15, 20)
        );

        JScrollPane scrollPane =
            new JScrollPane(characterPanel);

        scrollPane.setBorder(
            BorderFactory.createEmptyBorder()
        );

        add(scrollPane, BorderLayout.CENTER);

        // Footer statistik
        JPanel footer = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 35, 15)
        );

        footer.setBackground(
            new Color(230, 234, 245)
        );

        totalLabel = new JLabel();
        averageLabel = new JLabel();

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        averageLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        footer.add(totalLabel);
        footer.add(averageLabel);

        add(footer, BorderLayout.SOUTH);

        refreshList();

        setVisible(true);
    }

    // Memperbarui daftar karakter
    public void refreshList() {

        characterPanel.removeAll();

        ArrayList<Character> characters =
            manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel();

            card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
            );

            card.setBackground(Color.WHITE);

            card.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(215, 220, 230)
                    ),
                    new EmptyBorder(15, 25, 15, 25)
                )
            );

            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            // Nama dan role
            JLabel nameLabel = new JLabel(
                character.getName() +
                " - " + character.getType()
            );

            nameLabel.setFont(
                new Font("Arial", Font.BOLD, 25)
            );

            nameLabel.setForeground(
                new Color(55, 55, 55)
            );

            // Level
            JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel()
            );

            levelLabel.setFont(
                new Font("Arial", Font.BOLD, 17)
            );

            // HP dan Attack
            JLabel statsLabel = new JLabel(
                "HP: " + character.getHitPoints() +
                " | ATK: " + character.getAttack()
            );

            statsLabel.setFont(
                new Font("Arial", Font.BOLD, 17)
            );

            card.add(nameLabel);
            card.add(Box.createVerticalStrut(10));

            card.add(levelLabel);
            card.add(Box.createVerticalStrut(10));

            card.add(statsLabel);

            card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 155)
            );

            characterPanel.add(card);

            characterPanel.add(
                Box.createVerticalStrut(12)
            );
        }

        // Memperbarui statistik
        totalLabel.setText(
            "Total Karakter: " +
            manager.getTotalCharacters()
        );

        averageLabel.setText(
            "Rata-rata Level: " +
            String.format(
                "%.2f",
                manager.getAverageLevel()
            )
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}