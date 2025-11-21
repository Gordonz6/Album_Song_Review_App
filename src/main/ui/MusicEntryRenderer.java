package ui;

import model.*;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;

// Custom renderer for songs and albums
@ExcludeFromJacocoGeneratedReport
public class MusicEntryRenderer extends JPanel implements ListCellRenderer<MusicEntry> {
    private JLabel titleLabel;
    private JLabel artistLabel;
    private JLabel scoreLabel;
    private JPanel textPanel;

    // EFFECTS: Constructs a new renderer with initialized layout and styling for 
    //          title, artist, and score labels.
    public MusicEntryRenderer() {
        setLayout(new BorderLayout(10, 5));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        titleLabel = new JLabel();
        artistLabel = new JLabel();
        scoreLabel = new JLabel();

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        artistLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        scoreLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(artistLabel, BorderLayout.SOUTH);

        add(textPanel, BorderLayout.CENTER);
        add(scoreLabel, BorderLayout.EAST);
    }

    @Override
    // REQUIRES: value != null
    // MODIFIES: this
    // EFFECTS: Updates the labels to show the entry's details (title, artist, score), 
    //          sets background/foreground colors based on selection state, and returns this component.
    public Component getListCellRendererComponent(JList<? extends MusicEntry> list,
            MusicEntry value,
            int index,
            boolean isSelected,
            boolean cellHasFocus) {

        // // Display title, artist, and score
        titleLabel.setText(value.getTitle());
        artistLabel.setText(value.getArtist());
        scoreLabel.setText("⭐ " + String.format("%.1f", value.getScore()) + "/5.0");

        // setText(display);

        // Colors for selection
        if (isSelected) {
            setBackground(list.getSelectionBackground());
            titleLabel.setForeground(list.getSelectionForeground());
            artistLabel.setForeground(list.getSelectionForeground());
            scoreLabel.setForeground(list.getSelectionForeground());
        } else {
            setBackground(list.getBackground());
            titleLabel.setForeground(list.getForeground());
            artistLabel.setForeground(list.getForeground());
            scoreLabel.setForeground(list.getForeground());
        }
        setOpaque(true);
        return this;
    }
}
