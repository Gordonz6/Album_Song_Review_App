package ui;

import javax.swing.*;
import java.awt.*;

// Represents the graphical version of the Music Review Application
public class MusicReviewAppGUI extends JFrame {

    // EFFECTS: constructs the main GUI window
    public MusicReviewAppGUI() {
        super("Music Review App"); // sets window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(800, 600));
        setLayout(new BorderLayout());

        // placeholder
        JLabel welcomeLabel = new JLabel("Welcome to the Music Review App!", SwingConstants.CENTER);
        add(welcomeLabel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null); // centers window on screen
        setVisible(true);
    }

    // EFFECTS: runs the GUI version of the app
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MusicReviewAppGUI::new);
    }
}

