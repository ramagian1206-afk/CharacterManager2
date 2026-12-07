package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.text.ParseException;

public class CharacterFormPanel extends JPanel {

    private JTextField nameField;
    private JComboBox<CharacterType> roleCombo;
    private JSpinner levelSpinner;

    private JLabel errorLabel;
    private JButton addButton;

    private CharacterManager manager;
    private Runnable onSuccess;

    private Border originalBorder;

    public CharacterFormPanel(
        CharacterManager manager,
        Runnable onSuccess
    ) {

        this.manager = manager;
        this.onSuccess = onSuccess;

        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul
        JLabel title = new JLabel(
            "=== CHARACTER MANAGER ===",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(new Color(55, 100, 175));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        // Nama
        gbc.gridwidth = 1;

        addLabel("Nama Karakter", gbc, 1);

        nameField = new JTextField(20);
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        originalBorder = nameField.getBorder();

        gbc.gridx = 1;
        gbc.gridy = 1;
        add(nameField, gbc);

        // Role
        addLabel("Role", gbc, 2);

        roleCombo = new JComboBox<>(CharacterType.values());
        roleCombo.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(roleCombo, gbc);

        // Level
        addLabel("Level", gbc, 3);

        levelSpinner = new JSpinner(
            new SpinnerNumberModel(1, 1, 99, 1)
        );

        levelSpinner.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridx = 1;
        gbc.gridy = 3;
        add(levelSpinner, gbc);

        // Tombol tambah
        addButton = new JButton("Tambah Karakter");

        addButton.setFont(new Font("Arial", Font.BOLD, 16));
        addButton.setForeground(Color.WHITE);
        addButton.setBackground(new Color(55, 105, 205));
        addButton.setFocusPainted(false);

        gbc.gridx = 1;
        gbc.gridy = 4;
        add(addButton, gbc);

        // Pesan error
        errorLabel = new JLabel(" ");
        errorLabel.setFont(new Font("Arial", Font.BOLD, 14));
        errorLabel.setForeground(new Color(180, 65, 75));

        gbc.gridx = 1;
        gbc.gridy = 5;
        add(errorLabel, gbc);

        addButton.addActionListener(e -> addCharacter());
    }

    private void addLabel(
        String text,
        GridBagConstraints gbc,
        int row
    ) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(new Color(55, 55, 55));

        gbc.gridx = 0;
        gbc.gridy = row;

        add(label, gbc);
    }

    // Validasi nama secara berurutan
    private String validateName(String name) {

        // 1. Kelengkapan
        if (name == null || name.isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        // 2. Panjang
        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        // 3. Format
        if (!name.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
            return "Nama hanya boleh berisi huruf dan satu spasi antar kata.";
        }

        // 4. Keunikan
        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    private void showError(String message) {

        errorLabel.setText(message);

        nameField.setBorder(
            BorderFactory.createLineBorder(Color.RED, 2)
        );

        nameField.requestFocusInWindow();
    }

    private void clearError() {

        errorLabel.setText(" ");
        nameField.setBorder(originalBorder);
    }

    private void addCharacter() {

        clearError();

        String name = nameField.getText().trim();

        String error = validateName(name);

        if (error != null) {
            showError(error);
            return;
        }

        try {

            // Memastikan nilai spinner sudah dikonfirmasi
            levelSpinner.commitEdit();

            CharacterType type =
                (CharacterType) roleCombo.getSelectedItem();

            int level = (Integer) levelSpinner.getValue();

            // Constructor Model akan memvalidasi aturan karakter
            Character character =
                new Character(name, type, level);

            manager.addCharacter(character);

            clearError();

            nameField.setText("");
            roleCombo.setSelectedIndex(0);
            levelSpinner.setValue(1);

            if (onSuccess != null) {
                onSuccess.run();
            }

        } catch (ParseException ex) {

            errorLabel.setText(
                "Level harus berupa angka yang valid."
            );

        } catch (IllegalArgumentException ex) {

            // Menampilkan pesan asli dari Model
            errorLabel.setText(ex.getMessage());

        }
    }
}