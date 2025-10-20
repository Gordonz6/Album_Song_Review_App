package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class MusicCollectionTest {
    private MusicCollection testCollection;
    private Album testAlbum;
    private Song testSong1;
    private Song testSong2;
    private Song testSong3;

    @BeforeEach
    void runBefore() {
        testCollection = new MusicCollection();
        testAlbum = new Album("Definitely Maybe", "Oasis");
        testSong1 = new Song("Supersonic", "Oasis");
        testSong2 = new Song("Slide Away", "Oasis");
        testSong3 = new Song("Slide Away", "The Verve");
    }

    @Test
    void testConstructor() {
        assertTrue(testCollection.getMusicEntries().isEmpty());
    }

    @Test
    void testAddMusicEntry() {
        testCollection.addMusicEntry(testAlbum);
        assertFalse(testCollection.getMusicEntries().isEmpty());
        assertEquals(1, testCollection.getMusicEntries().size());
        assertEquals(testAlbum, testCollection.getMusicEntries().get(0));
    }

    @Test
    void testAddMusicEntryMultiple() {
        testCollection.addMusicEntry(testSong1);
        testCollection.addMusicEntry(testAlbum);
        assertFalse(testCollection.getMusicEntries().isEmpty());
        assertEquals(2, testCollection.getMusicEntries().size());
        assertEquals(testSong1, testCollection.getMusicEntries().get(0));
        assertEquals(testAlbum, testCollection.getMusicEntries().get(1));
    }

    @Test
    void testFindEntryByNameSuccessful() {
        testCollection.addMusicEntry(testSong1);
        List<MusicEntry> returnedEntries = testCollection.findEntriesByTitle("Supersonic");
        assertFalse(returnedEntries.isEmpty());
        assertEquals(1, returnedEntries.size());
        assertEquals(testSong1, returnedEntries.get(0));
    }

    @Test
    void testFindEntryByNameUnsuccessful() {
        testCollection.addMusicEntry(testSong3);
        List<MusicEntry> returnedEntries = testCollection.findEntriesByTitle("Last Christmas");
        assertTrue(returnedEntries.isEmpty());
        assertEquals(0, returnedEntries.size());
    }

    @Test
    void testFindEntryByNameMultiple() {
        testCollection.addMusicEntry(testSong1);
        testCollection.addMusicEntry(testSong2);
        testCollection.addMusicEntry(testSong3);
        List<MusicEntry> returnedEntries = testCollection.findEntriesByTitle("Slide Away");
        assertFalse(returnedEntries.isEmpty());
        assertEquals(2, returnedEntries.size());
        assertEquals(testSong2, returnedEntries.get(0));
        assertEquals(testSong3, returnedEntries.get(1));
    }

}
