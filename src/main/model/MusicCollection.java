package model;

import java.util.ArrayList;
import java.util.List;

// Represents a user's entire music entry collection.
public class MusicCollection {
    private List<MusicEntry> musicEntries;

    // EFFECTS: constructs an empty music entry collection
    public MusicCollection() {
        musicEntries = new ArrayList<MusicEntry>();
    }

    // EFFECTS: returns music entries that are in the collection
    public List<MusicEntry> getMusicEntries() {
        return new ArrayList<>(musicEntries);
    }

    // MODIFIES: this
    // EFFECTS: adds the given music entry to the collection
    public void addMusicEntry(MusicEntry musicEntry) {
        musicEntries.add(musicEntry);
    }

    // EFFECTS: if collections contains any music entries with the 
    //          given title, returns said music entries, if not, 
    //          returns empty list
    public List<MusicEntry> findEntriesByTitle(String title) {
        List<MusicEntry> matches = new ArrayList<MusicEntry>();
        for (MusicEntry entry : musicEntries) {
            if (entry.getTitle().equals(title)) {
                matches.add(entry);
            }
        }
        return matches;
    }
}
