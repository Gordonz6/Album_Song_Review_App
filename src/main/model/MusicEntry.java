package model;

import persistence.Writable;

// Represents a general music entry with a title, artist, score, and review
public abstract class MusicEntry implements Writable {
    protected String title;
    protected String artist;
    protected double score;
    protected String review;

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs a music entry with given title and artist,
    // sets default score to 0.0 and review to "No review yet."
    public MusicEntry(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.score = 0.0;
        this.review = "No review yet.";
    }

    // REQUIRES: score is [0.0, 5.0], review has a non-zero length
    // MODIFIES: this
    // EFFECTS: sets this music entry's score and review to the given
    // score and review
    public void setReview(double score, String review) {
        this.score = score;
        this.review = review;
    }

    // EFFECTS: returns this music entry's title
    public String getTitle() {
        return title;
    }

    // EFFECTS: returns this music entry's artist
    public String getArtist() {
        return artist;
    }

    // EFFECTS: returns this music entry's score
    public double getScore() {
        return score; // stub
    }

    // EFFECTS: returns this music entry's review
    public String getReview() {
        return review; // stub
    }

    // EFFECTS: returns a string summary of this item
    public abstract String getDetails();

    // EFFECTS: returns a string containing the title and artist of
    //          entry
    public abstract String toString();
}
