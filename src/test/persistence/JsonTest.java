package persistence;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Album;
import model.Song;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    // EFFECTS: checks that the song’s title, artist, score, and review match expected values
    protected void checkSong(String title, String artist, double score, String review, Song song) {
        assertEquals(title, song.getTitle());
        assertEquals(artist, song.getArtist());
        assertEquals(score, song.getScore());
        assertEquals(review, song.getReview());
    }

    // EFFECTS: checks that the album’s title, artist, score, and review match expected values,
    //          and that the album contains the expected list of song titles
    protected void checkAlbum(String title, String artist, int score, String review, List<Song> songs, Album album) {
        assertEquals(title, album.getTitle());
        assertEquals(artist, album.getArtist());
        assertEquals(score, album.getScore());
        assertEquals(review, album.getReview());

        assertEquals(songs.size(), album.getSongs().size());
        for (int i = 0; i < songs.size(); i++) {
            Song expectedSong = songs.get(i);
            Song actualSong = album.getSongs().get(i);
            checkSong(expectedSong.getTitle(), expectedSong.getArtist(),
                      expectedSong.getScore(), expectedSong.getReview(), actualSong);
        }
    }
}
