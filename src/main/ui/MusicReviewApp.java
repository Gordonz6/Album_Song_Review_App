package ui;

import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Album;
import model.MusicCollection;
import model.MusicEntry;
import model.Song;

import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

// Music review application
@ExcludeFromJacocoGeneratedReport
public class MusicReviewApp {
    private MusicCollection songCollection;
    private MusicCollection albumCollection;
    private Scanner input;
    private static final String SONGS_STORE = "./data/songs.json";
    private static final String ALBUMS_STORE = "./data/albums.json";
    private JsonWriter songWriter;
    private JsonReader songReader;
    private JsonWriter albumWriter;
    private JsonReader albumReader;

    // EFFECTS: runs the music review application
    public MusicReviewApp() {
        runMusicReview();
    }

    // MODIFIES: this
    // EFFECTS: main loop that manages menus
    private void runMusicReview() {
        songCollection = new MusicCollection();
        albumCollection = new MusicCollection();
        songCollection = new MusicCollection();
        albumCollection = new MusicCollection();
        songWriter = new JsonWriter(SONGS_STORE);
        songReader = new JsonReader(SONGS_STORE);
        albumWriter = new JsonWriter(ALBUMS_STORE);
        albumReader = new JsonReader(ALBUMS_STORE);
        input = new Scanner(System.in);


        boolean running = true;
        while (running) {
            displayMenu();
            String command = input.nextLine();

            if (command.equals("0")) {
                running = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("Goodbye!");

    }

    // EFFECTS: displays main menu of commands to users
    private void displayMenu() {
        System.out.println("\nMusic Review App");
        System.out.println("\t1. Manage Songs");
        System.out.println("\t2. Manage Albums");
        System.out.println("\t3. Search / View All");
        System.out.println("\t4. Save Collection");
        System.out.println("\t5. Load Collection");
        System.out.println("\t0. Quit");
        System.out.print("Choose a command: ");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("1")) {
            manageSongs();
        } else if (command.equals("2")) {
            manageAlbums();
        } else if (command.equals("3")) {
            viewSearchMenu();
        } else if (command.equals("4")) {
            saveCollections();
        } else if (command.equals("5")) {
            loadCollections();
        } else {
            System.out.println("Invalid command.");
        }
    }

    // EFFECTS: processes song related commands
    private void manageSongs() {
        boolean inMenu = true;
        while (inMenu) {
            displaySongMenu();

            String command = input.nextLine();
            if (command.equals("0")) {
                inMenu = false;
            } else if (command.equals("1")) {
                addSong();
            } else if (command.equals("2")) {
                viewAll(songCollection, "Songs");
            } else if (command.equals("3")) {
                addReview(songCollection);
            } else if (command.equals("4")) {
                searchByTitle(songCollection);
            } else {
                System.out.println("Invalid command");
            }
        }
    }

    // EFFECTS: displays menu for song related commands to users
    private void displaySongMenu() {
        System.out.println("\nSong Menu");
        System.out.println("1. Add Song");
        System.out.println("2. View All Songs");
        System.out.println("3. Edit Song Score / Review");
        System.out.println("4. Search Songs by Title");
        System.out.println("0. Back to Main Menu");
        System.out.print("Choose a command: ");
    }

    // EFFECTS: processes album related commands
    @SuppressWarnings("methodlength")
    private void manageAlbums() {
        boolean inMenu = true;
        while (inMenu) {
            displayAlbumMenu();

            String command = input.nextLine();
            if (command.equals("0")) {
                inMenu = false;
            } else if (command.equals("1")) {
                addAlbum();
            } else if (command.equals("2")) {
                addSongToAlbum();
            } else if (command.equals("3")) {
                viewAll(albumCollection, "Albums");
            } else if (command.equals("4")) {
                addReview(albumCollection);
            } else if (command.equals("5")) {
                searchByTitle(albumCollection);
            } else {
                System.out.println("Invalid command");
            }
        }
    }

    // EFFECTS: displays menu for album related commands to users
    private void displayAlbumMenu() {
        System.out.println("\nAlbum Menu");
        System.out.println("1. Add Album");
        System.out.println("2. Add Song to Album");
        System.out.println("3. View All Albums");
        System.out.println("4. Edit Album Score / Review");
        System.out.println("5. Search Albums by Title");
        System.out.println("0. Back to Main Menu");
        System.out.print("Choose an option: ");
    }

    // EFFECTS: processes commands to view individual entry or collections
    private void viewSearchMenu() {
        boolean inMenu = true;
        while (inMenu) {
            displayViewMenu();
            
            String command = input.nextLine();
            if (command.equals("0")) {
                inMenu = false;
            } else if (command.equals("1")) {
                viewAllCombined();
            } else if (command.equals("2")) {
                searchAll();
            } else {
                System.out.println("Invalid command");
            }
        }
    }

    // EFFECTS: displays menu for commands related to viewing collection
    private void displayViewMenu() {
        System.out.println("\nView / Search Menu");
        System.out.println("1. View All Items (Songs + Albums)");
        System.out.println("2. Search All by Title");
        System.out.println("0. Back to Main Menu");
        System.out.print("Choose an option: ");
    }

    // MODIFIES: this
    // EFFECTS: adds new song entry to myCollection
    private void addSong() {
        System.out.print("\nEnter song's title: ");
        String title = input.nextLine();
        System.out.print("Enter song's artist: ");
        String artist = input.nextLine();
        songCollection.addMusicEntry(new Song(title, artist));
        System.out.println("\nAdded Song: " + title + " by " + artist);
    }

    // MODIFIES: this
    // EFFECTS: adds new album entry to myCollection
    private void addAlbum() {
        System.out.print("\nEnter album's title: ");
        String title = input.nextLine();
        System.out.print("Enter album's artist: ");
        String artist = input.nextLine();
        albumCollection.addMusicEntry(new Album(title, artist));
        System.out.println("\nAdded Album: " + title + " by " + artist);
    }

    // MODIFIES: this
    // EFFECTS: adds new song entry to user selected album entry in myCollection
    private void addSongToAlbum() {
        System.out.print("\nEnter Album title: ");
        String albumTitle = input.nextLine();
        List<MusicEntry> matches = albumCollection.findEntriesByTitle(albumTitle);

        if (matches.isEmpty()) {
            System.out.println("Album not found.");
            return;
        }

        Album album = (Album) matches.get(0);
        System.out.print("Enter song's title: ");
        String title = input.nextLine();
        album.addSong(new Song(title, album.getArtist()));

        System.out.println("Added " + title + " to " + album.getTitle() + " by " + album.getArtist());
    }

    // MODIFIES: this
    // EFFECTS: adds review and score to user selected entry if in given collection,
    //          does nothing if entry not found
    private void addReview(MusicCollection collection) {
        System.out.print("\nEntry title: ");
        String title = input.nextLine();
        List<MusicEntry> matches = collection.findEntriesByTitle(title);

        if (matches.isEmpty()) {
            System.out.println("No matching entries found.");
            return;
        }

        System.out.println("Found " + matches.size() + " matching item(s).");
        MusicEntry entry = matches.get(0);
        System.out.print("Enter entry's score [0.0-5.0]: ");
        double score = Double.parseDouble(input.nextLine());
        System.out.print("Enter entry's review: ");
        String review = input.nextLine();
        entry.setReview(score, review);
        System.out.println("\nReview added for " + entry.getTitle());
        
    }

    // EFFECTS: displays all entries in given collection
    private void viewAll(MusicCollection collection, String label) {
        List<MusicEntry> entries = collection.getMusicEntries();
        if (entries.isEmpty()) {
            System.out.println("\n(No " + label.toLowerCase() + " in collection.)");
        } else {
            System.out.println("\n" + label + " in Collection");
            System.out.println("-----------------------------");
            for (MusicEntry entry : entries) {
                System.out.println(entry.getDetails());
                System.out.println("-----------------------------");
            }
        }
    }

    // EFFECTS: displays all song and album entries in collection
    private void viewAllCombined() {
        System.out.println("\n------ Full Collection ------");
        System.out.println("-----------------------------");
        viewAll(songCollection, "Songs");
        viewAll(albumCollection, "Albums");
    }

    // EFFECTS: searches for songa and albuma
    private void searchAll() {
        System.out.print("\nEnter entry's title: ");
        String title = input.nextLine();
        System.out.println("\n----------- Songs -----------");
        searchByTitleInCollection(songCollection, title);
        System.out.println("\n----------- Albums ----------");
        searchByTitleInCollection(albumCollection, title);
    }

    // EFFECTS: searches given collection
    private void searchByTitle(MusicCollection collection) {
        System.out.print("\nEnter title: ");
        String title = input.nextLine();
        System.out.println("\n-----------------------------");
        searchByTitleInCollection(collection, title);
    }

    // EFFECTS: searches given collection for entries with given title
    private void searchByTitleInCollection(MusicCollection collection, String title) {
        List<MusicEntry> matches = collection.findEntriesByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("Entry not found");
            System.out.println("-----------------------------");
        } else {
            for (MusicEntry entry : matches) {
                System.out.println(entry.getDetails());
                System.out.println("-----------------------------");
            }
        }
    }

    // EFFECTS: saves both song and album collections to files
    private void saveCollections() {
        try {
            songWriter.open();
            songWriter.write(songCollection);
            songWriter.close();

            albumWriter.open();
            albumWriter.write(albumCollection);
            albumWriter.close();

            System.out.println("Collections successfully saved to " + SONGS_STORE + " and " + ALBUMS_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write collections to files: " + SONGS_STORE + " and/or " + ALBUMS_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads both song and album collections from files
    private void loadCollections() {
        try {
            songCollection = songReader.read();
            albumCollection = albumReader.read();
            System.out.println("Collections successfully loaded from " + SONGS_STORE + " and " + ALBUMS_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read collections from files: " + SONGS_STORE + " and/or " + ALBUMS_STORE);
        }
    }
}
