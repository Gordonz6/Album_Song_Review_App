package persistence;
import model.MusicCollection;
import model.Album;
import model.Song;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads music collection from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads music collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public MusicCollection read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseMusicCollection(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses music collection from JSON object and returns it
    private MusicCollection parseMusicCollection(JSONObject jsonObject) {
        MusicCollection mc = new MusicCollection();
        addMusicEntries(mc, jsonObject);
        return mc;
    }

    // MODIFIES: mc
    // EFFECTS: parses thingies from JSON object and adds them to music collection
    private void addMusicEntries(MusicCollection mc, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("musicEntries");
        for (Object json : jsonArray) {
            JSONObject nextEntry = (JSONObject) json;
            addMusicEntry(mc, nextEntry);
        }
    }

    // MODIFIES: mc
    // EFFECTS: parses thingy from JSON object and adds it to music collection
    private void addMusicEntry(MusicCollection mc, JSONObject jsonObject) {
        String type = jsonObject.getString("type"); // assuming you include "type": "song" or "album" in toJson()

        String title = jsonObject.getString("title");
        String artist = jsonObject.getString("artist");
        int score = jsonObject.getInt("score");
        String review = jsonObject.getString("review");

        if (type.equals("song")) {
            Song song = new Song(title, artist) ;
            song.setReview(score, review);
            mc.addMusicEntry(song);
        } else if (type.equals("album")) {
            Album album = new Album(title, artist);
            album.setReview(score, review);
            JSONArray songsArray = jsonObject.getJSONArray("songs");
            for (Object songObj : songsArray) {
                JSONObject songJson = (JSONObject) songObj;
                Song song = new Song( songJson.getString("title"), songJson.getString("artist"));
                song.setReview(songJson.getInt("score"), songJson.getString("review"));
                album.addSong(song);
            }
            mc.addMusicEntry(album);
        }
    }
}
