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
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyMusicCollection() {
        try {
            MusicCollection mc = new MusicCollection();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyMusicCollection.json");
            writer.open();
            writer.write(mc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyMusicCollection.json");
            mc = reader.read();
            assertEquals(0, mc.getMusicEntries().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralMusicCollection() {
        try {
            MusicCollection mc = new MusicCollection();

            Song s1 = new Song("Shiver", "Coldplay");
            s1.setReview(5.0, "Beautiful track");
            Album a1 = new Album("Random Access Memories", "Daft Punk");
            a1.setReview(4.0, "Funky and retro");
            Song s2 = new Song("Get Lucky", "Daft Punk");
            s2.setReview(4.0, "Catchy!");
            a1.addSong(s2);

            mc.addMusicEntry(s1);
            mc.addMusicEntry(a1);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralMusicCollection.json");
            writer.open();
            writer.write(mc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralMusicCollection.json");
            mc = reader.read();

            assertEquals(2, mc.getMusicEntries().size());

            Song readSong = (Song) mc.getMusicEntries().get(0);
            checkSong("Shiver", "Coldplay", 5, "Beautiful track", readSong);

            Album readAlbum = (Album) mc.getMusicEntries().get(1);
            List<Song> expectedSongs = Arrays.asList(s2);
            checkAlbum("Random Access Memories", "Daft Punk", 4, "Funky and retro", expectedSongs, readAlbum);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}