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

        JButton addSongButton = new JButton("Add Song");
        JButton addAlbumButton = new JButton("Add Album");
        JButton addSongToAlbumButton = new JButton("Add Song to Album");
        JButton viewAlbumSongsButton = new JButton("View Songs in Album");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        buttonPanel.add(addSongButton);
        buttonPanel.add(addAlbumButton);
        buttonPanel.add(addSongToAlbumButton);
        buttonPanel.add(viewAlbumSongsButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        // Add Listeners
        addSongButton.addActionListener(e -> addSong());
        addAlbumButton.addActionListener(e -> addAlbum());
        addSongToAlbumButton.addActionListener(e -> addSongToAlbum());
        viewAlbumSongsButton.addActionListener(e -> viewSongsInAlbum());
        saveButton.addActionListener(e -> saveCollections());
        loadButton.addActionListener(e -> loadCollections());

        return buttonPanel;
    }

    // MODIFIES: this
    // EFFECTS: prompts user for song info and adds to collection and list
    private void addSong() {
        String title = JOptionPane.showInputDialog(this, "Enter Song Title:");
        if (isInvalidInput(title)) {
            return;
        }
        String artist = JOptionPane.showInputDialog(this, "Enter Artist:");
        if (isInvalidInput(artist)) {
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
        if (isInvalidInput(title)) {
            return;
        }
        String artist = JOptionPane.showInputDialog(this, "Enter Artist:");
        if (isInvalidInput(artist)) {
            return;
        }
        Album album = new Album(title, artist);
        albumCollection.addMusicEntry(album);
        albumModel.addElement(album);
    }

    // MODIFIES: this (albumCollection)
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

        // Refactored selection logic into a helper
        Song selectedSong = showEntrySelectionDialog("Choose Song", "Select a song to add:",
                songCollection.getMusicEntries().toArray());
        if (selectedSong == null) {
            return; // user canceled
        }

        Album selectedAlbum = showEntrySelectionDialog("Choose Album", "Select an album to add the song to:",
                albumCollection.getMusicEntries().toArray());
        if (selectedAlbum == null) {
            return; // user canceled
        }

        if (selectedAlbum.addSong(selectedSong)) {
            JOptionPane.showMessageDialog(this,
                    "Added \"" + selectedSong.getTitle() + "\" to album \"" + selectedAlbum.getTitle() + "\".",
                    "Song Added", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "That song is already in this album!",
                    "Duplicate Song", JOptionPane.WARNING_MESSAGE);
        }
        albumList.repaint();
    }

    // EFFECTS: lets user pick an album and view all its songs; allows optional song
    // removal
    private void viewSongsInAlbum() {
        if (albumCollection.getMusicEntries().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No albums available. Please add an album first.");
            return;
        }

        Album selectedAlbum = showEntrySelectionDialog("Choose Album", "Select an album to view its songs:",
                albumCollection.getMusicEntries().toArray());

        if (selectedAlbum == null) {
            return; // user canceled
        }

        // Refactored the song list display and remove logic into a helper
        showAlbumSongsAndPromptRemove(selectedAlbum);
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

            // Refactored model population into a helper
            populateModel(songModel, songCollection);
            populateModel(albumModel, albumCollection);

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

        // Refactored logic into helper methods
        editItem.addActionListener(e -> handleEditEntry(list));
        deleteItem.addActionListener(e -> handleDeleteEntry(list, model, collection));

        menu.add(editItem);
        menu.add(deleteItem);

        list.setComponentPopupMenu(menu);
    }

    // MODIFIES: this (songCollection or albumCollection)
    // EFFECTS: handles the logic for editing a selected list entry's review
    private void handleEditEntry(JList<MusicEntry> list) {
        int index = list.getSelectedIndex();
        if (index == -1) {
            return;
        }

        MusicEntry entry = list.getModel().getElementAt(index);
        String scoreInput = JOptionPane.showInputDialog(this, "Enter score [0.0 - 5.0]:", entry.getScore());
        if (scoreInput == null) {
            return; // user canceled
        }

        try {
            double score = Double.parseDouble(scoreInput);
            if (score < 0.0 || score > 5.0) {
                throw new NumberFormatException(); // Trigger catch block
            }

            String review = JOptionPane.showInputDialog(this, "Enter review:", entry.getReview());
            if (review == null) {
                return; // user canceled
            }

            entry.setReview(score, review);
            list.repaint(); // Repaint list to show new score
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid score. Please enter a number between 0.0 and 5.0.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this (song/album collection and song/album model)
    // EFFECTS: handles the logic for deleting a selected list entry
    private void handleDeleteEntry(JList<MusicEntry> list, DefaultListModel<MusicEntry> model,
            MusicCollection collection) {
        int index = list.getSelectedIndex();
        if (index == -1) {
            return;
        }

        MusicEntry entry = model.getElementAt(index);
        int choice = JOptionPane.showConfirmDialog(this, "Delete " + entry.getTitle() + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            model.remove(index);
            collection.removeMusicEntry(entry); // Assumes MusicCollection has this method
        }
    }

    // EFFECTS: allows double-clicking an album to view its songs
    private void enableAlbumDoubleClick() {
        albumList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) { // double-click
                    int index = albumList.locationToIndex(evt.getPoint());
                    if (index != -1) {
                        Album album = (Album) albumModel.get(index);
                        showAlbumSongsDialog(album);
                    }
                }
            }
        });
    }

    // EFFECTS: displays dialog showing songs in selected album
    private void showAlbumSongsDialog(Album album) {
        if (album.getSongs().isEmpty()) {
            JOptionPane.showMessageDialog(this, "This album has no songs yet.",
                    "Songs in " + album.getTitle(), JOptionPane.INFORMATION_MESSAGE);
            return;
        }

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

    // EFFECTS: checks if user input from a dialog is null or empty
    private boolean isInvalidInput(String input) {
        return input == null || input.trim().isEmpty();
    }

    // EFFECTS: shows a dialog to select an entry from a list. Returns selected
    // entry or null.
    private <T> T showEntrySelectionDialog(String title, String message, Object[] entries) {
        return (T) JOptionPane.showInputDialog(
                this,
                message,
                title,
                JOptionPane.PLAIN_MESSAGE,
                null,
                entries,
                null);
    }

    // MODIFIES: this (albumCollection)
    // EFFECTS: Displays songs in an album and prompts user to (optionally) remove
    // one
    private void showAlbumSongsAndPromptRemove(Album selectedAlbum) {
        List<Song> songs = selectedAlbum.getSongs();

        if (songs.isEmpty()) {
            JOptionPane.showMessageDialog(this, "This album has no songs yet.");
            return;
        }

        // Build a string with song details
        StringBuilder songListText = new StringBuilder();
        for (Song s : songs) {
            songListText.append("- ").append(s.getTitle());
            if (s.getScore() > 0) {
                songListText.append(" (Score: ").append(s.getScore()).append(")");
            }
            songListText.append("\n");
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                songListText.toString() + "\n\nDo you want to remove a song?",
                "Songs in " + selectedAlbum.getTitle(),
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            removeSongFromAlbum(selectedAlbum);
        }
    }

    // MODIFIES: this (albumCollection)
    // EFFECTS: lets user choose a song to remove from the album
    private void removeSongFromAlbum(Album selectedAlbum) {
        if (selectedAlbum.getSongs().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No songs to remove.");
            return;
        }

        Song songToRemove = showEntrySelectionDialog("Remove Song", "Select a song to remove:",
                selectedAlbum.getSongs().toArray());

        if (songToRemove != null) {
            selectedAlbum.removeSong(songToRemove); // Assumes Album has this method
            JOptionPane.showMessageDialog(this,
                    "Removed \"" + songToRemove.getTitle() + "\" from album \"" + selectedAlbum.getTitle() + "\".");
            albumList.repaint();
        }
    }

    // MODIFIES: model
    // EFFECTS: clears the given model and repopulates it from the given collection
    private void populateModel(DefaultListModel<MusicEntry> model, MusicCollection collection) {
        model.clear();
        for (MusicEntry entry : collection.getMusicEntries()) {
            model.addElement(entry);
        }
    }
}