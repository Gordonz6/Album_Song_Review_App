package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a user's entire music entry collection.
public class MusicCollection implements Writable {
    private List<MusicEntry> musicEntries;

    // EFFECTS: constructs an empty music entry collection
    public MusicCollection() {
        musicEntries = new ArrayList<MusicEntry>();
    }

    // EFFECTS: returns music entries that are in the collection
    public List<MusicEntry> getMusicEntries() {
        return new ArrayList<>(musicEntries);
    }

    // EFFECTS: returns a list of all songs in this collection
    public List<Song> getSongs() {
        List<Song> songs = new ArrayList<>();
        for (MusicEntry entry : musicEntries) {
            if (entry instanceof Song) {
                songs.add((Song) entry);
            }
        }
        return songs;
    }

    // EFFECTS: returns a list of all albums in this collection
    public List<Album> getAlbums() {
        List<Album> albums = new ArrayList<>();
        for (MusicEntry entry : musicEntries) {
            if (entry instanceof Album) {
                albums.add((Album) entry);
            }
        }
        return albums;
    }

    // MODIFIES: this
    // EFFECTS: adds the given music entry to the collection
    public void addMusicEntry(MusicEntry musicEntry) {
        musicEntries.add(musicEntry);
        EventLog.getInstance().logEvent(new Event("Entry Added: " + musicEntry.toString()));
    }

    // MODIFIES: this
    // EFFECTS: removes the given music entry to the collection
    public void removeMusicEntry(MusicEntry musicEntry) {
        musicEntries.remove(musicEntry);
        EventLog.getInstance().logEvent(new Event("Entry Removed: " + musicEntry.toString()));
    }

    // EFFECTS: if collections contains any music entries with the
    // given title, returns said music entries, if not,
    // returns empty list
    public List<MusicEntry> findEntriesByTitle(String title) {
        List<MusicEntry> matches = new ArrayList<MusicEntry>();
        for (MusicEntry entry : musicEntries) {
            if (entry.getTitle().equalsIgnoreCase(title)) {
                matches.add(entry);
            }
        }
        return matches;
    }

    @Override

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (MusicEntry entry : musicEntries) {
            jsonArray.put(entry.toJson());
        }

        json.put("musicEntries", jsonArray);
        return json;
    }
}
