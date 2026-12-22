
    package DiaryApp.test;

    import DiaryApp.src.Entry;
    import org.junit.jupiter.api.Test;

    import java.time.LocalDateTime;

    import static org.junit.jupiter.api.Assertions.assertEquals;
    import static org.junit.jupiter.api.Assertions.assertNotNull;

    public class EntryTest {


        @Test
        public void testCreateEntryStoresIdTitleAndBody() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");



            assertEquals(1, entry.getId());
            assertEquals("My Inspiration", entry.getTitle());
            assertEquals("Today i was inspired", entry.getBody());
        }

        @Test
        public void testCreateEntrySetsDateCreated() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");

            assertNotNull(entry.getDateCreated());
        }

        @Test
        public void testSetIdUpdatesId() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");
            entry.setId(5);

            assertEquals(5, entry.getId());
        }
        @Test
        public void testSetTitleUpdatesTitle() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");
            entry.setTitle("New Title");

            assertEquals("New Title", entry.getTitle());
        }


        @Test
        public void testSetBodyUpdatesBody() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");
            entry.setBody("Updated body");

            assertEquals("Updated body", entry.getBody());
        }


        @Test
        public void testSetDateCreatedUpdatesDate() {
            Entry entry = new Entry(1, "My Inspiration", "Today i was inspired");
            LocalDateTime newDate = LocalDateTime.of(2026, 12, 21, 10, 30);
            entry.setDateCreated(newDate);

            assertEquals(newDate, entry.getDateCreated());
        }
    }

