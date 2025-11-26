package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents an album entry with a title, artist, list of songs, score,
// and review.
public class Album extends MusicEntry {
    private List<Song> songs;

    // REQUIRES: title and artist has a non-zero length
    // EFFECTS: constructs an empty album with given title and artist,
    // creates empty song list and sets default score to 0 and
    // review to "No review yet."
    public Album(String title, String artist) {
        super(title, artist);
        songs = new ArrayList<Song>();
        EventLog.getInstance().logEvent(new Event("Entry Created: " + toString()));
    }

    // REQUIRES: song is not null
    // MODIFIES: this
    // EFFECTS: adds the given song to this album's list of songs.
    public boolean addSong(Song song) {
        for (Song s : songs) {
            if (s.getTitle().equalsIgnoreCase(song.getTitle())
                    && s.getArtist().equalsIgnoreCase(song.getArtist())) {
                return false;
            }
        }

        EventLog.getInstance().logEvent(new Event("Song Added To Album: " + song.toString() 
                + " added to " + toString()));
        songs.add(song);
        return true;
    }

    // REQUIRES: song is not null
    // MODIFIES: this
    // EFFECTS: removes the given song from this album's list of songs.
    public void removeSong(Song song) {
        EventLog.getInstance().logEvent(new Event("Song Removed From Album: " + song.toString() 
                + " removed from " + toString()));
        songs.remove(song);
    }

    // EFFECTS: returns the songs in album
    public List<Song> getSongs() {
        return songs;
    }

    // EFFECTS: returns a string summary of this item
    @Override
    public String getDetails() {
        String details = "Album: " + title + "\nArtist: " + artist + "\nScore: " + score + "\nReview: " + review;
        if (songs.isEmpty()) {
            return details;
        } else {
            details += "\nTracklist:";
            for (Song song : songs) {
                details += "\n ";
                details += song.getTitle();
            }
            return details;
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", "album");
        json.put("title", title);
        json.put("artist", artist);
        json.put("score", score);
        json.put("review", review);

        JSONArray jsonSongs = new JSONArray();
        for (Song s : songs) {
            jsonSongs.put(s.toJson());
        }
        json.put("songs", jsonSongs);

        return json;
    }

    @Override
    public String toString() {
        return "[Album] " + title + " by " + artist;
    }
}
