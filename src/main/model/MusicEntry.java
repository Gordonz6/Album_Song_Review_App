package model;

public abstract class MusicEntry {
    private String title;

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs a music entry with given title and artist,
    //          sets default score to 0 and review to "No review yet."
    public MusicEntry(String title, String artist) {
        // stub
    }

    // REQUIRES: review has a non-zero length
    // MODIFIES: this
    // EFFECTS: sets this music entry's score and review to the given
    //          score and review
    public void addReview(double score, String review) {
        // stub
    }

    // EFFECTS: returns this music entry's title
    public String getTitle() {
        return ""; // stub
    }

    // EFFECTS: returns this music entry's artist
    public String getArtist() {
        return ""; // stub
    }

    // EFFECTS: returns this music entry's score
    public double getScore() {
        return 0.0; // stub
    }

    // EFFECTS: returns this music entry's review
    public String getReview() {
        return ""; // stub
    }
}
