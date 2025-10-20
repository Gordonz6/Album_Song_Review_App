package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Album;
import model.MusicCollection;
import model.MusicEntry;
import model.Song;

// Music review application
@ExcludeFromJacocoGeneratedReport
public class MusicReviewApp {
    private MusicCollection myCollection;
    private Scanner input;

    // EFFECTS: runs the music review application
    public MusicReviewApp() {
        runMusicReview();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runMusicReview() {
        boolean running = true;
        String command;

        myCollection = new MusicCollection();
        input = new Scanner(System.in);

        while (running) {
            displayMenu();
            command = input.nextLine();

            if (command.equals("0")) {
                running = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("Goodbye!");

    }

    // EFFECTS: displays menu of commands to users
    private void displayMenu() {
        System.out.println("\nSelect Command:");
        System.out.println("\t1. Add Album");
        System.out.println("\t2. Add Song");
        System.out.println("\t3. Add Song to Album");
        System.out.println("\t4. Add/Edit Review");
        System.out.println("\t5. View All Items");
        System.out.println("\t6. View Item Details");
        System.out.println("\t0. Quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("1")) {
            addAlbum();
        } else if (command.equals("2")) {
            addSong();
        } else if (command.equals("3")) {
            addSongToAlbum();
        } else if (command.equals("4")) {
            addReviewAndScore();
        } else if (command.equals("5")) {
            viewAllItems();
        } else if (command.equals("6")) {
            viewItem();
        } else {
            System.out.println("Invalid command.");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds new album entry to myCollection
    private void addAlbum() {
        MusicEntry entry;

        System.out.print("\nEnter album's title: ");
        String title = input.nextLine();
        System.out.print("Enter album's artist: ");
        String artist = input.nextLine();
        entry = new Album(title, artist);
        myCollection.addMusicEntry(entry);
        System.out.println("\nAdded Album: " + title + " by " + artist);
    }

    // MODIFIES: this
    // EFFECTS: adds new song entry to myCollection
    private void addSong() {
        MusicEntry entry;

        System.out.print("\nEnter song's title: ");
        String title = input.nextLine();
        System.out.print("Enter song's artist: ");
        String artist = input.nextLine();
        entry = new Song(title, artist);
        myCollection.addMusicEntry(entry);
        System.out.println("\nAdded Song: " + title + " by " + artist);

        // System.out.print("\nSelect Command:");
        // System.out.print("\t1. Add Reivew");
        // System.out.print("\t2. Return to Menu (Any Other Button)");
        // String command = input.nextLine();
        // if (command.equals("1")) {}
    }

    // MODIFIES: this
    // EFFECTS: adds new song entry to user selected album entry in myCollection
    private void addSongToAlbum() {
        System.out.print("\nAlbum title: ");
        String albumTitle = input.nextLine();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(albumTitle);

        Album targetAlbum = null;
        for (MusicEntry entry : matches) {
            if (entry instanceof Album) {
                targetAlbum = (Album) entry;
                break;
            }
        }

        if (targetAlbum == null) {
            System.out.println("\nAlbum not found. ");
            return;
        }

        System.out.print("Enter song's title: ");
        String title = input.nextLine();
        targetAlbum.addSong(new Song(title, targetAlbum.getArtist()));
        System.out.println("\nAdded " + title + " to " + targetAlbum.getTitle() + " by " + targetAlbum.getArtist());
    }

    // MODIFIES: this
    // EFFECTS: adds review and score to user selected entry if in collection,
    //          does nothing if entry not found
    private void addReviewAndScore() {
        System.out.print("\nEntry title: ");
        String title = input.nextLine();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("No entries found.");
            return;
        }

        System.out.println("Found " + matches.size() + " matching item(s).");
        MusicEntry entry = matches.get(0);

        System.out.print("Enter entry's score [0.0-5.0]: ");
        double score = Double.parseDouble(input.nextLine());
        System.out.print("Enter entry's review: ");
        String review = input.nextLine();
        entry.setReview(score, review);
        System.out.println("\nReview added!");
    }

    // EFFECTS: displays all entries in myCollection
    private void viewAllItems() {
        if (myCollection.getMusicEntries().isEmpty()) {
            System.out.println("\nYour collection is empty.");
        } else {
            System.out.println("\nCollection: ");
            System.out.println("------------------------------");
            for (MusicEntry entry : myCollection.getMusicEntries()) {
                System.out.println(entry.getDetails());
                System.out.println("------------------------------");
            }
        }
    }

    // EFFECTS: display selected music entry in myCollection if found
    private void viewItem() {
        System.out.print("\nEnter entry's title: ");
        String title = input.nextLine();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(title);

        if (matches.isEmpty()) {
            System.out.println("\nNo entries found with given title.");
        } else {
            System.out.println("\n------------------------------");
            for (MusicEntry entry : matches) {
                System.out.println(entry.getDetails());
                System.out.println("------------------------------");
            }
        }
    }
}
