package ui;

import javax.swing.*;
import java.awt.*;

// Represents the graphical version of the Music Review Application
public class MusicReviewAppGUI extends JFrame {

    private DefaultListModel<String> songModel;
    private DefaultListModel<String> albumModel;
    private JList<String> songList;
    private JList<String> albumList;

    // EFFECTS: constructs the main GUI window
    public MusicReviewAppGUI() {
        super("Music Review App"); // sets window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        songModel = new DefaultListModel<>();
        albumModel = new DefaultListModel<>();

        songList = new JList<>(songModel);
        albumList = new JList<>(albumModel);
        JPanel buttonPanel = new JPanel();
        JButton addSongButton = new JButton("Add Song");
        JButton addAlbumButton = new JButton("Add Album");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        buttonPanel.add(addSongButton);
        buttonPanel.add(addAlbumButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        add(buttonPanel, BorderLayout.SOUTH);   

        add(new JScrollPane(songList));
        add(new JScrollPane(albumList));
        
        setVisible(true);
    }

    // EFFECTS: runs the GUI version of the app
    public static void main(String[] args) {
        new MusicReviewAppGUI();
    }
}

