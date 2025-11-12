package ui;

import javax.swing.*;

import model.Album;
import model.MusicCollection;
import model.MusicEntry;
import model.Song;

import java.awt.*;

// Represents the graphical version of the Music Review Application
public class MusicReviewAppGUI extends JFrame {

    private MusicCollection songCollection;
    private MusicCollection albumCollection;

    private DefaultListModel<MusicEntry> songModel;
    private DefaultListModel<MusicEntry> albumModel;    
    private JList<MusicEntry> songList;
    private JList<MusicEntry> albumList;

    private JButton addSongButton;
    private JButton addAlbumButton;
    private JButton saveButton;
    private JButton loadButton;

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

        songList.setCellRenderer(new MusicEntryRenderer());
        albumList.setCellRenderer(new MusicEntryRenderer());

        songCollection = new MusicCollection();
        albumCollection = new MusicCollection();
        JPanel buttonPanel = new JPanel();
        addSongButton = new JButton("Add Song");
        addAlbumButton = new JButton("Add Album");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");

        buttonPanel.add(addSongButton);
        buttonPanel.add(addAlbumButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        addSongButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog(this, "Enter Song Title:");
            if (title == null || title.isEmpty()) {
                return;
            }
            String artist = JOptionPane.showInputDialog(this, "Enter Artist:");
            if (artist == null || artist.isEmpty()) {
                return;
            }
            Song song = new Song(title, artist);
            songCollection.addMusicEntry(song);
            songModel.addElement(song);
        });

        addAlbumButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog(this, "Enter Album Title:");
            if (title == null || title.isEmpty()) {
                return;
            }
            String artist = JOptionPane.showInputDialog(this, "Enter Artist:");
            if (artist == null || artist.isEmpty()) {
                return;
            }
            Album album = new Album(title, artist);
            albumCollection.addMusicEntry(album);
            albumModel.addElement(album);
        });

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

