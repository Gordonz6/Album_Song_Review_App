package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Album;
import model.MusicCollection;
import model.MusicEntry;
import model.Song;

public class MusicReviewApp {
    private MusicCollection myCollection;
    private Scanner input;


    public MusicReviewApp() {
        myCollection = new MusicCollection();
        input = new Scanner(System.in);
        runMusicReview();
    }

    private void runMusicReview() {
        boolean running = true;
        int command;

        while (running) {
            displayMenu();
            command = input.nextInt();

            if (command == 0) {
                running = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("Goodbye!");

    }

    private void displayMenu() {
        System.out.println("\nSelect Command:");
        System.out.println("1. Add Album");
        System.out.println("2. Add Song");
        System.out.println("3. Add Song to Album");
        System.out.println("4. Add Review");
        System.out.println("5. View All Items");
        System.out.println("6. View Item Details");
        System.out.println("0. Quit");
    }

    private void processCommand(int command) {
        if (command == 1) {
            addAlbum();
        } else if (command == 2) {
            addSong();
        } else if (command == 3) {
            addSongToAlbum();
        } else if (command == 4) {
            addReviewAndScore();
        } else if (command == 5) {
            viewAllItems();
        } else if (command == 6) {
            viewItem();
        } else {
            System.out.println("Invalid command.");
        }
    }

    private void addAlbum() {
        MusicEntry entry;

        System.out.print("Enter album's title: ");
        String title = input.nextLine();
        System.out.print("Enter album's artist: ");
        String artist = input.nextLine();
        entry = new Album(title, artist);
        myCollection.addMusicEntry(entry);
        System.out.println("\nAdded Album: " + title + " by " + artist);
    }

    private void addSong() {
        MusicEntry entry;

        System.out.print("Enter song's title: ");
        String title = input.nextLine();
        System.out.print("Enter song's artist: ");
        String artist = input.nextLine();
        entry = new Song(title, artist);
        myCollection.addMusicEntry(entry);
        System.out.println("\nAdded Song: " + title + " by " + artist);
    }

    private void addSongToAlbum() {
        System.out.print("Album title: ");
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
            System.out.println("Album not found. ");
            return;
        }

        System.out.print("Enter song's title: ");
        String title = input.nextLine();
        System.out.print("Enter song's artist: ");
        String artist = input.nextLine();
        targetAlbum.addSong(new Song(title, artist));
        System.out.println("Added " + title + " to " + targetAlbum.getTitle());
    }

    private void addReviewAndScore() {
        System.out.print("Entry title: ");
        String title = input.nextLine();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("No entries found.");
            return;
        }

        System.out.println("Found " + matches.size() + " matching item(s).");
        MusicEntry entry = matches.get(0); // Placeholder Solution, too sleepy

        System.out.print("Enter entry's score: ");
        double score = input.nextDouble();
        System.out.print("Enter entry's review: ");
        String review = input.nextLine();
        entry.setReview(score, review);
        System.out.println("Review added!");

        // String title = "";
        // List<MusicEntry> matches = new ArrayList<>();
        // boolean entriesNotFound = true;

        // while (entriesNotFound) {
        //     System.out.print("\nEnter entry's title: ");
        //     title = input.next();
        //     matches = myCollection.findEntriesByTitle(title);
        //     entriesNotFound = matches.isEmpty();
        //     if (entriesNotFound) {
        //         System.out.println("No entries found with given title.");
        //     }
        // }

        // MusicEntry entry = selectEntry(matches);

        // System.out.print("Enter a score [0.0-5.0]: ");
        // double score = input.nextDouble();
        // System.out.print("Enter a brief review: ");
        // String review = input.nextLine();

        // entry.setReview(score, review);
    }



    private void viewAllItems() {
        if (myCollection.getMusicEntries().isEmpty()) {
            System.out.println("Your collection is empty.");
        } else {
            System.out.println("\nCollection: ");
            for (MusicEntry entry : myCollection.getMusicEntries()) {
                System.out.println("------------------------------");
                System.out.println(entry.getDetails());
                System.out.println("------------------------------");
            }   
        }
    }

    //     if (myCollection.getMusicEntries().isEmpty()) {
    //         System.out.println("Your collection is empty.");
    //     } else {
    //         System.out.println("\nYour Collection:");
    //         for (MusicEntry item : myCollection.getMusicEntries()) {
    //             System.out.println(item);
    //         }
    //     }
    // }

    // private void viewSpecificItems() {
    //     String title = "";
    //     List<MusicEntry> matches = new ArrayList<>();
    //     boolean entriesNotFound = true;

    //     while (entriesNotFound) {
    //         System.out.print("\nEnter entry's title: ");
    //         title = input.next();
    //         matches = myCollection.findEntriesByTitle(title);
    //         entriesNotFound = matches.isEmpty();
    //         if (entriesNotFound) {
    //             System.out.println("No entries found with given title.");
    //         }
    //     }
        
    //     MusicEntry entry = selectEntry(matches);

    //     System.out.println("\nDetails: ");
    //     System.out.println("\t" + entry.getTitle() + " by " + entry.getArtist());
    //     System.out.println("\tScore: " + entry.getScore());
    //     System.out.println("\tReview: " + entry.getReview());

    //     if (entry instanceof Album) {
    //         displayAlbum(null);
    //     }
    // }

    private void viewItem() {
        System.out.print("Enter entry's title: ");
        String title = input.nextLine();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(title);

        if (matches.isEmpty()) {
            System.out.println("No entries found with given title.");
        } else {
            for (MusicEntry entry : matches) {
                System.out.println("------------------------------");
                System.out.println(entry.getDetails());
                System.out.println("------------------------------");
            }
        }
    }
    // private MusicEntry selectEntry(List<MusicEntry> matches) {
    //     return null;
    // }
}
