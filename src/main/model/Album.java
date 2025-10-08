package model;

import java.util.List;
import java.util.ArrayList;

public class Album extends MusicEntry{

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs an empty album with given title and artist,
    //          creates empty song list and sets default score to 0 and 
    //          review to "No review yet."
    public Album(String title, String artist) {
        super(title, artist); // stub
    }

    // REQUIRES: song is not null
    // MODIFIES: this
    // EFFECTS: adds the given song to this album's list of songs.
    public void addSong(Song song) {
        // stub
    }

    // EFFECTS: returns the songs in album
    public List<Song> getSongs() {
        return new ArrayList<Song>();
    }

    // // REQUIRES: review has a non-zero length
    // // MODIFIES: this
    // // EFFECTS: updates this song's score and review to the given score
    // //          and review
    // public void addReview(double score, String review) {
    //     // stub
    // }

    // // EFFECTS: returns this song's title
    // public String getTitle() {
    //     return ""; // stub
    // }

    // // EFFECTS: returns this song's artist
    // public String getArtist() {
    //     return ""; // stub
    // }

    // // EFFECTS: returns this song's score
    // public double getScore() {
    //     return 0.0; // stub
    // }

    // // EFFECTS: returns this song's review
    // public String getReview() {
    //     return ""; // stub
}
