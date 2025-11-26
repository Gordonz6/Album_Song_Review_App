package model;

import org.json.JSONObject;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a song entry with a title, artist, score, and review.
public class Song extends MusicEntry {

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs a new song with given title and artist,
    // sets default score to 0 and review to "No review yet."
    public Song(String title, String artist) {
        // stub
        super(title, artist);
        EventLog.getInstance().logEvent(new Event("Entry Created: " + toString()));
    }

    // EFFECTS: returns a string summary of this item
    @Override
    public String getDetails() {
        String details = "Song: " + title + "\nArtist: " + artist + "\nScore: " + score + "\nReview: " + review;
        return details;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", "song");
        json.put("title", title);
        json.put("artist", artist);
        json.put("score", score);
        json.put("review", review);
        return json;
    }

    @Override
    public String toString() {
        return "[Song] " + title + " by " + artist;
    }
}
