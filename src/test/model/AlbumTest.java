package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class AlbumTest {
    private Album testAlbum;
    private Song testSong1;
    private Song testSong2;
    private Song testSong3;
    private Song testSong1dupe1;
    private Song testSong1dupe2;

    @BeforeEach
    void runBefore() {
        testAlbum = new Album("Room On Fire", "The Strokes");
        testSong1 = new Song("Reptilia", "The Strokes");
        testSong2 = new Song("Automatic Stop", "The Strokes");
        testSong3 = new Song("Reptilia", "The Brokes");
        testSong1dupe1 = new Song("reptilia", "The Strokes");
        testSong1dupe2 = new Song("reptilia", "the strokes");
    }

    @Test
    void testConstructor() {
        assertEquals("Room On Fire", testAlbum.getTitle());
        assertEquals("The Strokes", testAlbum.getArtist());
        assertEquals(0.0, testAlbum.getScore());
        assertEquals("No review yet.", testAlbum.getReview());
        assertTrue(testAlbum.getSongs().isEmpty());
    }

    @Test
    void testAddSong() {
        assertTrue(testAlbum.addSong(testSong1));
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(1, testAlbum.getSongs().size());
        assertEquals(testSong1, testAlbum.getSongs().get(0));
    }

    @Test
    void testAddSongMultiple() {
        assertTrue(testAlbum.addSong(testSong2));
        assertTrue(testAlbum.addSong(testSong1));
        assertTrue(testAlbum.addSong(testSong3));
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(3, testAlbum.getSongs().size());
        assertEquals(testSong2, testAlbum.getSongs().get(0));
        assertEquals(testSong1, testAlbum.getSongs().get(1));
        assertEquals(testSong3, testAlbum.getSongs().get(2));
    }

    @Test
    void testAddSongDuplicate() {
        assertTrue(testAlbum.addSong(testSong1));
        assertFalse(testAlbum.addSong(testSong1dupe1));
        assertFalse(testAlbum.addSong(testSong1dupe2));
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(1, testAlbum.getSongs().size());
        assertEquals(testSong1, testAlbum.getSongs().get(0));
    }

    @Test
    void testRemoveSong() {
        testAlbum.addSong(testSong1);
        testAlbum.removeSong(testSong1);
        assertTrue(testAlbum.getSongs().isEmpty());
        assertEquals(0, testAlbum.getSongs().size());
    }

    @Test
    void testRemoveSongMultiple() {
        testAlbum.addSong(testSong1);
        testAlbum.addSong(testSong2);
        testAlbum.removeSong(testSong1);
        testAlbum.removeSong(testSong2);
        assertTrue(testAlbum.getSongs().isEmpty());
        assertEquals(0, testAlbum.getSongs().size());
    }

    @Test
    void testRemoveSongNone() {
        testAlbum.addSong(testSong1);
        testAlbum.removeSong(testSong2);
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(1, testAlbum.getSongs().size());
        assertEquals(testSong1, testAlbum.getSongs().get(0));
    }

    @Test
    void testAddReview() {
        testAlbum.setReview(4.0, "Great Album!");
        assertEquals(4.0, testAlbum.getScore());
        assertEquals("Great Album!", testAlbum.getReview());

        testAlbum.setReview(4.5, "It grew on me!");
        assertEquals(4.5, testAlbum.getScore());
        assertEquals("It grew on me!", testAlbum.getReview());
    }

    @Test
    void testAddReviewBoundary() {
        testAlbum.setReview(0.1, ".");
        assertEquals(0.1, testAlbum.getScore());
        assertEquals(".", testAlbum.getReview());

        testAlbum.setReview(5.0, "-");
        assertEquals(5.0, testAlbum.getScore());
        assertEquals("-", testAlbum.getReview());
    }

    @Test
    public void testGetDetailsNoSongs() {
        testAlbum.setReview(4.0, "Great Album!");
        String details = testAlbum.getDetails();
        assertTrue(details.contains("Album: Room On Fire"));
        assertTrue(details.contains("Artist: The Strokes"));
        assertTrue(details.contains("Score: 4.0"));
        assertTrue(details.contains("Review: Great Album!"));
    }

    @Test
    public void testGetDetailsHasSongs() {
        testAlbum.setReview(4.0, "Great Album!");
        testAlbum.addSong(testSong1);
        testAlbum.addSong(testSong2);
        String details = testAlbum.getDetails();
        assertTrue(details.contains("Album: Room On Fire"));
        assertTrue(details.contains("Artist: The Strokes"));
        assertTrue(details.contains("Score: 4.0"));
        assertTrue(details.contains("Review: Great Album!"));
        assertTrue(details.contains("Tracklist:"));
        assertTrue(details.contains("Reptilia"));
        assertTrue(details.contains("Automatic Stop"));
    }

    @Test
    public void testToString() {
        assertEquals("[Album] Room On Fire by The Strokes", testAlbum.toString());
    }
}
