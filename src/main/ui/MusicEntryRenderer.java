package ui;
import model.*;
import javax.swing.*;
import java.awt.*;

// Custom renderer for songs and albums
public class MusicEntryRenderer extends JPanel implements ListCellRenderer<MusicEntry> {
    private JLabel titleLabel;
    private JLabel artistLabel;

    public MusicEntryRenderer() {
        setLayout(new BorderLayout());
        titleLabel = new JLabel();
        artistLabel = new JLabel();
        add(titleLabel, BorderLayout.NORTH);
        add(artistLabel, BorderLayout.SOUTH);
    }

    @Override
    public Component getListCellRendererComponent(
            JList<? extends MusicEntry> list, MusicEntry entry,
            int index, boolean isSelected, boolean cellHasFocus) {

        titleLabel.setText(entry.getTitle());
        artistLabel.setText("by " + entry.getArtist());
        if (isSelected) {
            setBackground(Color.LIGHT_GRAY);
        } else {
            setBackground(Color.WHITE);
        }
        setOpaque(true);
        return this;
    }
}