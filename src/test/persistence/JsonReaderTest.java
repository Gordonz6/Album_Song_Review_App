package persistence;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Album;
import model.MusicCollection;
import model.Song;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            MusicCollection mc = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyMusicCollection() {
        JsonReader reader = new JsonReader("./data/testWriterEmptyMusicCollection.json");
        try {
            MusicCollection mc = reader.read();
            assertEquals(0, mc.getMusicEntries().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralMusicCollection() {
        JsonReader reader = new JsonReader("./data/testWriterGeneralMusicCollection.json");
        try {
            MusicCollection mc = reader.read();
            assertEquals(2, mc.getMusicEntries().size());

            Song readSong = (Song) mc.getMusicEntries().get(0);
            checkSong("Shiver", "Coldplay", 5, "Beautiful track", readSong);

            Album readAlbum = (Album) mc.getMusicEntries().get(1);
            Song s2 = new Song("Get Lucky", "Daft Punk");
            s2.setReview(4.0, "Catchy!");
            List<Song> expectedSongs = Arrays.asList(s2);
            checkAlbum("Random Access Memories", "Daft Punk", 4, "Funky and retro", expectedSongs, readAlbum);
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}

