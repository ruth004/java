package datastructure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {

    @Test
    public void testIsMapEmpty() {
        Map Map = new Map();

        assertTrue(Map.isMapEmpty());
    }

    @Test
    public void testAddOrUpdateEntry() {
        Map Map = new Map();

        Map.addOrUpdateEntry("hope", 85);

        assertEquals(85, Map.getValueByKey("hope"));
    }

    @Test
    public void testAddMultipleEntries() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.addOrUpdateEntry("David", 90);
        Map.addOrUpdateEntry("jahdiel", 75);

        assertEquals(3, Map.getMapSize());
    }

    @Test
    public void testUpdateEntry() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.addOrUpdateEntry("Jahson", 95);

        assertEquals(95, Map.getValueByKey("Jahson"));
    }

    @Test
    public void testGetValueByKey() {
        Map Map = new Map();

        Map.addOrUpdateEntry("David", 90);

        assertEquals(90, Map.getValueByKey("David"));
    }

    @Test
    public void testRemoveEntryByKey() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.removeEntryByKey("Jahson");

        assertFalse(Map.containsKey("Jahson"));
    }

    @Test
    public void testContainsKey() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahdiel", 75);

        assertTrue(Map.containsKey("Jahdiel"));
        assertFalse(Map.containsKey("David"));
    }

    @Test
    public void testContainsValue() {
        Map Map = new Map();

        Map.addOrUpdateEntry("jada", 85);

        assertTrue(Map.containsValue(85));
        assertFalse(Map.containsValue(50));
    }

    @Test
    public void testIGetMapSize() {
        Map myMap = new Map();

        myMap.addOrUpdateEntry("Jahson", 85);
        myMap.addOrUpdateEntry("David", 90);

        assertEquals(2, myMap.getMapSize());
    }

    @Test
    public void testIfICanClearAllEntries() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.addOrUpdateEntry("David", 90);

        Map.clearAllEntries();

        assertTrue(Map.isMapEmpty());
        assertEquals(0, Map.getMapSize());
    }

    @Test
    public void testIfICanGetAllKeys() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.addOrUpdateEntry("David", 90);

        assertTrue(Map.getAllKeys().contains("Jahson"));
        assertTrue(Map.getAllKeys().contains("David"));
    }

    @Test
    public void testICanGetAllValues() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahson", 85);
        Map.addOrUpdateEntry("David", 90);

        assertTrue(Map.getAllValues().contains(85));
        assertTrue(Map.getAllValues().contains(90));
    }

    @Test
    public void testIDisplayEntries() {
        Map Map = new Map();

        Map.addOrUpdateEntry("Jahdiel", 85);

        assertDoesNotThrow(() -> Map.displayEntries());
    }
}

