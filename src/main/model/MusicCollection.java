package model;

import java.util.ArrayList;
import java.util.List;

// Represents a user's entire music entry collection.
public class MusicCollection {

    // EFFECTS: constructs an empty music entry collection
    public MusicCollection() {
        // stub
    }

    // EFFECTS: returns collection of music entries
    public List<MusicEntry> getMusicEntries() {
        return null;
    }

    // MODIFIES: this
    // EFFECTS: adds the given music entry to the collection
    public void addMusicEntry(MusicEntry musicEntry) {
        // stub
    }

    // EFFECTS: if collections contains any music entries with the 
    //          given title, returns said music entries, if not, 
    //          returns null
    public List<MusicEntry> findEntriesByTitle(String title) {
        return null;
    }
}
