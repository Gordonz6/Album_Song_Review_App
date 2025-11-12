package ui;

import model.*;
import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;

// Custom renderer for songs and albums
@ExcludeFromJacocoGeneratedReport
public class MusicEntryRenderer extends JLabel implements ListCellRenderer<MusicEntry> {
    private JLabel titleLabel;
    private JLabel artistLabel;
    private JLabel scoreLabel;

    public MusicEntryRenderer() {
        setLayout(new BorderLayout(5, 5));
        titleLabel = new JLabel();
        artistLabel = new JLabel();
        scoreLabel = new JLabel();

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        artistLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        scoreLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.NORTH);
        textPanel.add(artistLabel, BorderLayout.CENTER);

        add(textPanel, BorderLayout.CENTER);
        add(artistLabel, BorderLayout.EAST);
    }

    // @Override
    // public Component getListCellRendererComponent(
    // JList<? extends MusicEntry> list, MusicEntry entry,
    // int index, boolean isSelected, boolean cellHasFocus) {

    // titleLabel.setText(entry.getTitle());
    // artistLabel.setText("by " + entry.getArtist());
    // if (isSelected) {
    // setBackground(new Color(200, 220, 255));
    // } else {
    // if (entry instanceof Album) {
    // setBackground(new Color(245, 235, 255));
    // } else {
    // setBackground(new Color(235, 245, 255));
    // }
    // }
    // setOpaque(true);
    // return this;
    // }

    @Override
    public Component getListCellRendererComponent(JList<? extends MusicEntry> list,
            MusicEntry value,
            int index,
            boolean isSelected,
            boolean cellHasFocus) {

        // Display title, artist, and score
        String display = value.getTitle() + " — " + value.getArtist()
                + "   ⭐ " + String.format("%.1f", value.getScore()) + "/5.0";

        setText(display);

        // Colors for selection
        if (isSelected) {
            setBackground(new Color(245, 235, 255));
        } else {
            setBackground(new Color(235, 245, 255));
        }
        setOpaque(true);
        return this;
    }
}