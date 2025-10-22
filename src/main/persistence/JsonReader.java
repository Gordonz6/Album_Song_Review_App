package persistence;
import model.MusicCollection;
import model.Album;
import model.Song;

import java.io.IOException;

import org.json.*;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads music collection from JSON data stored in file
public class JsonReader {

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads music collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public MusicCollection read() throws IOException {
        return null; // stub
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null; // stub
    }

    // EFFECTS: parses music collection from JSON object and returns it
    private MusicCollection parseMusicCollection(JSONObject jsonObject) {
        return null; // stub
    }

    // MODIFIES: mc
    // EFFECTS: parses thingies from JSON object and adds them to music collection
    private void addMusicEntries(MusicCollection mc, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: mc
    // EFFECTS: parses thingy from JSON object and adds it to music collection
    private void addMusicEntry(MusicCollection mc, JSONObject jsonObject) {
        // stub
    }
}
