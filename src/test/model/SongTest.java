package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class SongTest {
    private Song testSong;

    @BeforeEach
    void runBefore() {
        testSong = new Song("Reptilia", "The Strokes");
    }

    @Test
    void testConstructor() {
        assertEquals("Reptilia", testSong.getTitle());
        assertEquals("The Strokes", testSong.getArtist());
        assertEquals(0.0, testSong.getScore());
        assertEquals("No review yet.", testSong.getReview());
    }

    @Test
    void testAddReview() {
        testSong.setReview(4.0, "Great Song!");
        assertEquals(4.0, testSong.getScore());
        assertEquals("Great Song!", testSong.getReview());

        testSong.setReview(4.5, "It grew on me!");
        assertEquals(4.5, testSong.getScore());
        assertEquals("It grew on me!", testSong.getReview());
    }

    @Test
    void testAddReviewBoundary() {
        testSong.setReview(0.1, ".");
        assertEquals(0.1, testSong.getScore());
        assertEquals(".", testSong.getReview());

        testSong.setReview(5.0, "-");
        assertEquals(5.0, testSong.getScore());
        assertEquals("-", testSong.getReview());
    }

    @Test
    public void testGetDetails() {
        testSong.setReview(4.0, "Great Song!");
        String details = testSong.getDetails();
        assertTrue(details.contains("Song: Reptilia"));
        assertTrue(details.contains("Artist: The Strokes"));
        assertTrue(details.contains("Score: 4.0"));
        assertTrue(details.contains("Review: Great Song!"));
    }

    @Test
    public void testToString() {
        assertEquals("[Song] Reptilia by The Strokes", testSong.toString());
    }
}
