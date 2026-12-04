
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public class AppTheme {

    // ==============================
    // COLORS
    // ==============================

    public static final Color BACKGROUND =
            new Color(245, 247, 250);

    public static final Color TEXT_COLOR =
            new Color(45, 52, 65);

    public static final Color GOLD =
            new Color(212, 160, 35);

    public static final Color WARRIOR_COLOR =
            new Color(255, 226, 220);

    public static final Color MAGE_COLOR =
            new Color(225, 220, 255);

    public static final Color ARCHER_COLOR =
            new Color(215, 245, 225);

    public static final Color HEALER_COLOR =
            new Color(220, 240, 250);

    public static final Color LEGEND_BACKGROUND =
            new Color(235, 239, 245);

    public static final Color STATUS_BACKGROUND =
            new Color(230, 235, 242);

    // ==============================
    // FONTS
    // ==============================

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 24);

    public static final Font NORMAL_FONT =
            new Font("SansSerif", Font.PLAIN, 14);

    public static final Font BOLD_FONT =
            new Font("SansSerif", Font.BOLD, 14);

    public static final Font GOLD_FONT =
            BOLD_FONT.deriveFont(16f);

    public static final Font STATUS_FONT =
            new Font("SansSerif", Font.PLAIN, 12);

    // ==============================
    // CONSTANTS
    // ==============================

    public static final int LEVEL_GOLD_THRESHOLD = 5;

    // ==============================
    // BORDERS
    // ==============================

    public static final Border CARD_BORDER =
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 220, 228), 1
                ),
                BorderFactory.createEmptyBorder(
                    10, 12, 10, 12
                )
            );

    public static final Border MAIN_BORDER =
            BorderFactory.createEmptyBorder(
                15, 15, 15, 15
            );

    public static final Border LEGEND_BORDER =
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 220, 228), 1
                ),
                BorderFactory.createEmptyBorder(
                    12, 10, 12, 10
                )
            );

    public static final Border STATUS_BORDER =
            BorderFactory.createEmptyBorder(
                8, 10, 8, 10
            );

    // ==============================
    // COLOR BERDASARKAN ROLE
    // ==============================

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return BACKGROUND;
        }

        switch (type) {

            case WARRIOR:
                return WARRIOR_COLOR;

            case MAGE:
                return MAGE_COLOR;

            case ARCHER:
                return ARCHER_COLOR;

            case HEALER:
                return HEALER_COLOR;

            default:
                return BACKGROUND;
        }
    }
}
