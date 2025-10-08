package model;

public class Song extends MusicEntry{

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs a new song with given title and artist,
    //          sets default score to 0 and review to "No review yet."
    public Song(String title, String artist) {
        super(title, artist); //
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
    // }
}
