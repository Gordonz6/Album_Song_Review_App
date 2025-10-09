package ui;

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
        String command = null;

        while (running) {
            displayMenu();
            command = input.nextLine().toLowerCase();

            if (command.equals("q")) {
                running = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("Goodbye!");

    }

    private void displayMenu() {
        System.out.println("\nSelect Command:");
        System.out.println("\t1 -> Add Album or Song");
        System.out.println("\t2 -> Add Review and Score");
        System.out.println("\t3 -> View All Items");
        System.out.println("\t4 -> View a Specific Item");
        System.out.println("\tq -> Quit");
    }

    private void processCommand(String command) {
        if (command.equals("1")) {
            addMusicEntry();
        } else if (command.equals("2")) {

        } else if (command.equals("3")) {
            
        } else if (command.equals("4")) {
            
        } else {
            System.out.println("Invalid command.");
        }
    }

    private void addMusicEntry() {
        MusicEntry entry;
        String type = "";

        while (!(type.equals("s") || type.equals("a"))) {
            System.out.print("\nSelect Entry Type:");
            System.out.println("\ts -> Song");
            System.out.println("\ta -> Album");
            type = input.next();
            type = type.toLowerCase();
        }

        System.out.print("\nEnter entry's title: ");
        String title = input.next();
        System.out.print("\nEnter entry's artist: ");
        String artist = input.next();

        if (type.equals("s")) {
            entry = new Song(title, artist);
            type = "song";
        } else {
            entry = new Album(title, artist);
            type = "album";
        }

        myCollection.addMusicEntry(entry);
        System.out.println("Added " + type + ": " + title + " by " + artist);
    }

    private void addReviewAndScore() {
        System.out.print("\nEnter entry's title: ");
        String title = input.next();
        List<MusicEntry> matches = myCollection.findEntriesByTitle(title);

        if (matches.isEmpty()) {
            System.out.println("No entries found with given title.");
        }


        // MusicEntry entry = selectEntry(matches);
    }

    // private MusicEntry selectEntry( List<MusicEntry> matches) {

    // }

    private void viewAllItems() {}
}
