package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SongTest {
    private Song testSong;

    @BeforeEach
    void runBefore() {
        testSong = new Song("Reptilia", "The Strokes");
    }

    @Test
    void TestConstructor() {
        assertEquals("Reptilia", testSong.getTitle());
        assertEquals("The Strokes", testSong.getArtist());
        assertEquals(0.0, testSong.getScore());
        assertEquals("No review yet.", testSong.getReview());
    }

    @Test
    void TestAddReview() {
        testSong.addReview(4.0, "Great Song!");
        assertEquals(4.0, testSong.getScore());
        assertEquals("Great Song!", testSong.getReview());

        testSong.addReview(4.5, "It grew on me!");
        assertEquals(4.5, testSong.getScore());
        assertEquals("It grew on me!", testSong.getReview());
    }

    @Test
    void TestAddReviewBoundary() {
        testSong.addReview(0.1, ".");
        assertEquals(0.1, testSong.getScore());
        assertEquals(".", testSong.getReview());

        testSong.addReview(5.0, "-");
        assertEquals(5.0, testSong.getScore());
        assertEquals("-", testSong.getReview());
    }

}
