package ui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Album;
import model.MusicCollection;
import model.MusicEntry;
import model.Song;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

// Represents the graphical version of the Music Review Application
@ExcludeFromJacocoGeneratedReport
public class MusicReviewAppGUI extends JFrame {
    private static final String SONGS_STORE = "./data/songs.json";
    private static final String ALBUMS_STORE = "./data/albums.json";

    private MusicCollection songCollection;
    private MusicCollection albumCollection;

    private JsonWriter jsonWriterSongs;
    private JsonWriter jsonWriterAlbums;
    private JsonReader jsonReaderSongs;
    private JsonReader jsonReaderAlbums;

    private DefaultListModel<MusicEntry> songModel;
    private DefaultListModel<MusicEntry> albumModel;
    private JList<MusicEntry> songList;
    private JList<MusicEntry> albumList;

    private JButton addSongButton;
    private JButton addAlbumButton;
    private JButton addSongToAlbumButton;
    private JButton viewAlbumSongsButton;
    private JButton saveButton;
    private JButton loadButton;

    // EFFECTS: constructs the main GUI window
    public MusicReviewAppGUI() {
        super("🎶 Music Review App");

        songCollection = new MusicCollection();
        albumCollection = new MusicCollection();

        jsonWriterSongs = new JsonWriter(SONGS_STORE);
        jsonWriterAlbums = new JsonWriter(ALBUMS_STORE);
        jsonReaderSongs = new JsonReader(SONGS_STORE);
        jsonReaderAlbums = new JsonReader(ALBUMS_STORE);

        initializeGraphics();
        addListContextMenus();
        enableAlbumDoubleClick();
    }

    // MODIFIES: this
    // EFFECTS: initializes main window and its panels
    private void initializeGraphics() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 550);
        setLayout(new BorderLayout(10, 10));

        add(createListPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // EFFECTS: creates and returns a panel containing JLists for songs and albums
    private JPanel createListPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 0));

        songModel = new DefaultListModel<>();
        albumModel = new DefaultListModel<>();

        songList = new JList<>(songModel);
        albumList = new JList<>(albumModel);

        songList.setCellRenderer(new MusicEntryRenderer());
        albumList.setCellRenderer(new MusicEntryRenderer());

        songList.setFixedCellHeight(60);
        albumList.setFixedCellHeight(60);

        panel.add(createScrollPanel(songList, "🎵 Songs"));
        panel.add(createScrollPanel(albumList, "💿 Albums"));

        return panel;
    }

    // EFFECTS: creates and returns a scrollable panel with a titled border
    private JScrollPane createScrollPanel(JList<MusicEntry> list, String title) {
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createTitledBorder(title));
        return scrollPane;
    }

    // EFFECTS: creates and returns a panel with control buttons
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();

        addSongButton = new JButton("Add Song");
        addAlbumButton = new JButton("Add Album");
        addSongToAlbumButton = new JButton("Add Song to Album");
        viewAlbumSongsButton = new JButton("View Songs in Album");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");

        buttonPanel.add(addSongButton);
        buttonPanel.add(addAlbumButton);
        buttonPanel.add(addSongToAlbumButton);
        buttonPanel.add(viewAlbumSongsButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        addButtonListeners();

        return buttonPanel;
    }

    // MODIFIES: this
    // EFFECTS: adds listeners for add, save, and load buttons
    private void addButtonListeners() {
        addSongButton.addActionListener(e -> addSong());
        addAlbumButton.addActionListener(e -> addAlbum());
        addSongToAlbumButton.addActionListener(e -> addSongToAlbum());
        viewAlbumSongsButton.addActionListener(e -> viewSongsInAlbum());
        saveButton.addActionListener(e -> saveCollections());
        loadButton.addActionListener(e -> loadCollections());
    }

    // MODIFIES: this
    // EFFECTS: prompts user for song info and adds to collection and list
    private void addSong() {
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
    }

    // MODIFIES: this
    // EFFECTS: prompts user for album info and adds to collection and list
    private void addAlbum() {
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
    }

    // EFFECTS: allows user to add an existing song to an existing album
    private void addSongToAlbum() {
        if (songCollection.getMusicEntries().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No songs available. Please add songs first.");
            return;
        }
        if (albumCollection.getMusicEntries().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No albums available. Please add albums first.");
            return;
        }

        // Prompt user to choose a song
        Song selectedSong = (Song) JOptionPane.showInputDialog(
                this,
                "Select a song to add:",
                "Choose Song",
                JOptionPane.PLAIN_MESSAGE,
                null,
                songCollection.getMusicEntries().toArray(),
                null);

        if (selectedSong == null) {
            return; // user canceled
        }

        // Prompt user to choose an album
        Album selectedAlbum = (Album) JOptionPane.showInputDialog(
                this,
                "Select an album to add the song to:",
                "Choose Album",
                JOptionPane.PLAIN_MESSAGE,
                null,
                albumCollection.getMusicEntries().toArray(),
                null);

        if (selectedAlbum == null) {
            return; // user canceled
        }

        if (selectedAlbum.addSong(selectedSong)) {
            JOptionPane.showMessageDialog(this,
                    "Added \"" + selectedSong.getTitle() + "\" to album \"" + selectedAlbum.getTitle() + "\".",
                    "Song Added",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "That song is already in this album!",
                    "Duplicate Song",
                    JOptionPane.WARNING_MESSAGE);
        }

        // Refresh album list display
        albumList.repaint();
    }

    // EFFECTS: lets user pick an album and view all its songs; allows optional song
    // removal
    private void viewSongsInAlbum() {
        if (albumCollection.getMusicEntries().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No albums available. Please add an album first.");
            return;
        }

        // Prompt user to choose which album to view
        Album selectedAlbum = (Album) JOptionPane.showInputDialog(
                this,
                "Select an album to view its songs:",
                "Choose Album",
                JOptionPane.PLAIN_MESSAGE,
                null,
                albumCollection.getMusicEntries().toArray(),
                null);

        if (selectedAlbum == null) {
            return; // user canceled
        }

        // Get the songs in the selected album
        List<Song> songs = selectedAlbum.getSongs();

        if (songs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "This album has no songs yet.");
            return;
        }

        // Build a string with song details
        StringBuilder songList = new StringBuilder();
        for (Song s : songs) {
            songList.append("- ").append(s.getTitle())
                    .append(" by ").append(s.getArtist());
            if (s.getScore() > 0) {
                songList.append(" (Score: ").append(s.getScore()).append(")");
            }
            songList.append("\n");
        }

        // Show the list of songs
        int choice = JOptionPane.showConfirmDialog(
                this,
                songList.toString() + "\n\nDo you want to remove a song?",
                "Songs in " + selectedAlbum.getTitle(),
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            removeSongFromAlbum(selectedAlbum);
        }
    }

    // MODIFIES: selectedAlbum
    // EFFECTS: lets user choose a song to remove from the album
    private void removeSongFromAlbum(Album selectedAlbum) {
        if (selectedAlbum.getSongs().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No songs to remove.");
            return;
        }

        Song songToRemove = (Song) JOptionPane.showInputDialog(
                this,
                "Select a song to remove:",
                "Remove Song",
                JOptionPane.PLAIN_MESSAGE,
                null,
                selectedAlbum.getSongs().toArray(),
                null);

        if (songToRemove != null) {
            selectedAlbum.removeSong(songToRemove);
            JOptionPane.showMessageDialog(this,
                    "Removed \"" + songToRemove.getTitle() + "\" from album \"" + selectedAlbum.getTitle() + "\".");
            albumList.repaint();
        }
    }

    // EFFECTS: saves both song and album collections to file
    private void saveCollections() {
        try {
            jsonWriterSongs.open();
            jsonWriterSongs.write(songCollection);
            jsonWriterSongs.close();

            jsonWriterAlbums.open();
            jsonWriterAlbums.write(albumCollection);
            jsonWriterAlbums.close();

            JOptionPane.showMessageDialog(this, "Collections successfully saved!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: Unable to save collection.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads both song and album collections from file
    private void loadCollections() {
        try {
            songCollection = jsonReaderSongs.read();
            albumCollection = jsonReaderAlbums.read();

            songModel.clear();
            albumModel.clear();

            for (MusicEntry song : songCollection.getMusicEntries()) {
                songModel.addElement(song);
            }
            for (MusicEntry album : albumCollection.getMusicEntries()) {
                albumModel.addElement(album);
            }

            JOptionPane.showMessageDialog(this, "Collections successfully loaded!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error: Unable to load collection.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: adds right-click menu to both song and album lists
    private void addListContextMenus() {
        addContextMenuToList(songList, songModel, songCollection);
        addContextMenuToList(albumList, albumModel, albumCollection);
    }

    // EFFECTS: creates and attaches context menu for given list
    private void addContextMenuToList(JList<MusicEntry> list, DefaultListModel<MusicEntry> model,
            MusicCollection collection) {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem editItem = new JMenuItem("Edit Score / Review");
        JMenuItem deleteItem = new JMenuItem("Delete");

        editItem.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index != -1) {
                MusicEntry entry = model.get(index);
                String scoreInput = JOptionPane.showInputDialog(this, "Enter score [0.0 - 5.0]:", entry.getScore());
                if (scoreInput == null) {
                    return;
                }
                double score = Double.parseDouble(scoreInput);
                String review = JOptionPane.showInputDialog(this, "Enter review:", entry.getReview());
                entry.setReview(score, review);
                list.repaint();
            }
        });

        deleteItem.addActionListener(e -> {
            int index = list.getSelectedIndex();
            if (index != -1) {
                MusicEntry entry = model.remove(index);
                collection.getMusicEntries().remove(entry);
            }
        });

        menu.add(editItem);
        menu.add(deleteItem);

        list.setComponentPopupMenu(menu);
    }

    // EFFECTS: allows double-clicking an album to view its songs
    private void enableAlbumDoubleClick() {
        albumList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) { // double-click
                    int index = albumList.locationToIndex(evt.getPoint());
                    if (index != -1) {
                        Album album = (Album) albumModel.get(index);
                        showAlbumSongs(album);
                    }
                }
            }
        });
    }

    // EFFECTS: displays dialog showing songs in selected album
    private void showAlbumSongs(Album album) {
        DefaultListModel<String> songTitles = new DefaultListModel<>();
        for (Song song : album.getSongs()) {
            songTitles.addElement(song.getTitle() + " by " + song.getArtist());
        }

        JList<String> list = new JList<>(songTitles);
        list.setBorder(BorderFactory.createTitledBorder(album.getTitle() + " — " + album.getArtist()));
        list.setVisibleRowCount(6);

        JOptionPane.showMessageDialog(this, new JScrollPane(list),
                "Songs in " + album.getTitle(), JOptionPane.INFORMATION_MESSAGE);
    }
}
