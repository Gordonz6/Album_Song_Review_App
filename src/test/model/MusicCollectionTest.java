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
    private Album testAlbum1;
    private Album testAlbum2;
    private Song testSong1;
    private Song testSong2;
    private Song testSong3;

    @BeforeEach
    void runBefore() {
        testCollection = new MusicCollection();
        testAlbum1 = new Album("Definitely Maybe", "Oasis");
        testAlbum2 = new Album("A Storm In Heaven", "The Verve");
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
        testCollection.addMusicEntry(testAlbum1);
        testCollection.addMusicEntry(testAlbum2);
        assertFalse(testCollection.getMusicEntries().isEmpty());
        assertEquals(2, testCollection.getMusicEntries().size());
        assertEquals(2, testCollection.getAlbums().size());
        assertEquals(testAlbum1, testCollection.getMusicEntries().get(0));
        assertEquals(testAlbum2, testCollection.getMusicEntries().get(1));
        assertEquals(testAlbum1, testCollection.getAlbums().get(0));
        assertEquals(testAlbum2, testCollection.getAlbums().get(1));
    }

    @Test
    void testAddMusicEntryMultipleTypes() {
        testCollection.addMusicEntry(testSong1);
        testCollection.addMusicEntry(testAlbum1);
        testCollection.addMusicEntry(testSong2);
        assertFalse(testCollection.getMusicEntries().isEmpty());
        assertEquals(3, testCollection.getMusicEntries().size());
        assertEquals(2, testCollection.getSongs().size());
        assertEquals(1, testCollection.getAlbums().size());
        assertEquals(testSong1, testCollection.getMusicEntries().get(0));
        assertEquals(testAlbum1, testCollection.getMusicEntries().get(1));
        assertEquals(testSong2, testCollection.getMusicEntries().get(2));
        assertEquals(testSong1, testCollection.getSongs().get(0));
        assertEquals(testSong2, testCollection.getSongs().get(1));
        assertEquals(testAlbum1, testCollection.getAlbums().get(0));
    }

    @Test
    void testRemoveMusicEntry() {
        testCollection.addMusicEntry(testSong1);
        testCollection.addMusicEntry(testAlbum1);
        testCollection.removeMusicEntry(testSong1);
        assertFalse(testCollection.getMusicEntries().isEmpty());
        assertEquals(1, testCollection.getMusicEntries().size());
        assertEquals(0, testCollection.getSongs().size());
        assertEquals(1, testCollection.getAlbums().size());
        assertEquals(testAlbum1, testCollection.getAlbums().get(0));
    }

    @Test
    void testRemoveMusicEntryAll() {
        testCollection.addMusicEntry(testSong1);
        testCollection.addMusicEntry(testAlbum1);
        testCollection.removeMusicEntry(testSong1);
        testCollection.removeMusicEntry(testAlbum1);
        assertTrue(testCollection.getMusicEntries().isEmpty());
        assertEquals(0, testCollection.getMusicEntries().size());
        assertEquals(0, testCollection.getSongs().size());
        assertEquals(0, testCollection.getAlbums().size());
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
