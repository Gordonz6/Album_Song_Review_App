package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AlbumTest {
    private Album testAlbum;
    private Song testSong1;
    private Song testSong2;

    @BeforeEach
    void runBefore() {
        testAlbum = new Album("Room On Fire", "The Strokes");
        testSong1 = new Song("Reptilia", "The Strokes");
        testSong2 = new Song("Automatic Stop", "The Strokes");
    }

    @Test
    void TestConstructor() {
        assertEquals("Room On Fire", testAlbum.getTitle());
        assertEquals("The Strokes", testAlbum.getArtist());
        assertEquals(0.0, testAlbum.getScore());
        assertEquals("No review yet.", testAlbum.getReview());
    }

    @Test
    void testAddSong() {
        testAlbum.addSong(testSong1);
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(1, testAlbum.getSongs().size());
        assertEquals(testSong1, testAlbum.getSongs().get(0));
    }

    @Test
    void testAddSongMultiple() {
        testAlbum.addSong(testSong1);
        assertFalse(testAlbum.getSongs().isEmpty());
        assertEquals(1, testAlbum.getSongs().size());
        assertEquals(testSong1, testAlbum.getSongs().get(0));
    }

    @Test
    void TestAddReview() {
        testAlbum.addReview(4.0, "Great Album!");
        assertEquals(4.0, testAlbum.getScore());
        assertEquals("Great Album!", testAlbum.getReview());

        testAlbum.addReview(4.5, "It grew on me!");
        assertEquals(4.5, testAlbum.getScore());
        assertEquals("It grew on me!", testAlbum.getReview());
    }

    @Test
    void TestAddReviewBoundary() {
        testAlbum.addReview(0.1, ".");
        assertEquals(0.1, testAlbum.getScore());
        assertEquals(".", testAlbum.getReview());

        testAlbum.addReview(5.0, "-");
        assertEquals(5.0, testAlbum.getScore());
        assertEquals("-", testAlbum.getReview());
    }
}
