package oop.ui;

import java.awt.*;

public class Theme {

    // Main Background (Dark Blue)
    public static final Color BACKGROUND = new Color(0x154c79); // Dark Blue for main background

    // Header & Buttons
    public static final Color HEADER_BG = new Color(0x154c79); // Same as background
    public static final Color BUTTON_BG = new Color(0xFDF5E6); // Cream/Beige
    public static final Color BUTTON_TEXT = new Color(0x000000);

    // Score Panel (Light Blue Box)
    public static final Color SCORE_BOX_BG = new Color(0xAAB8C2); // Light Blue/Greyish
    public static final Color SCORE_TITLE = new Color(0x154c79); // Dark Blue text

    // Board
    public static final Color BOARD_BG = new Color(0xFDF5E6); // Cream/Beige
    public static final Color GRID_BG = new Color(0xCDC1B4);  // Empty tile placeholder

    // Text
    public static final Color TEXT_WHITE = new Color(0xFFFFFF);
    public static final Color TEXT_DARK = new Color(0x154c79);

    // Tiles
public static Color tileColor(int value) {
    return switch (value) {
        case 0   -> new Color(0xD6CDC4);   // Empty
        case 2   -> new Color(0xD3D3D3);   // Light Grey
        case 4   -> new Color(0xAAB8C2);   // Grey-Blue
        case 8   -> new Color(0x7EA0B7);   // Light Blue
        case 16  -> new Color(0x5D8AA8);   // Medium Blue
        case 32  -> new Color(0x4682B4);   // Steel Blue
        case 64  -> new Color(0x154c79);   // Dark Blue
        case 128 -> new Color(0x103A5C);   // Darker Navy
        case 256 -> new Color(0x0B2942);   // Deep Navy
        case 512 -> new Color(0x091F33);   // Almost Black-Blue
        case 1024 -> new Color(0x0A1627);  // Very Deep Blue
        case 2048 -> new Color(0xFFD700);  // Gold (ชนะ!)
        default -> new Color(0x000000);
    };
}
    
    public static Color tileTextColor(int value) {
        return value <= 4 ? new Color(0xFFFFFF) : Color.WHITE; // Adjust if needed
    }
}
