
    package DiaryApp.test;

    import DiaryApp.src.Diary;
    import DiaryApp.src.Entry;
    import org.junit.jupiter.api.Test;

    import java.util.ArrayList;

    import static org.junit.Assert.assertEquals;


    public class DiaryTest {


        @Test
        public void testCreateDiaryStoresUsernameAndPassword() {
            Diary diary = new Diary("ada", "1234");

            assertEquals("ada", diary.getUsername());
            assertEquals("1234", diary.getPassword());
            assertEquals(false, diary.isIslocked());
            assertEquals(0, diary.getEntries().size());
        }


        @Test
        public void testSetUsernameUpdatesUsername() {
            Diary diary = new Diary("ada", "1234");
            diary.setUsername("grace");

            assertEquals("grace", diary.getUsername());
        }


        @Test
        public void testSetPasswordUpdatesPassword() {
            Diary diary = new Diary("ada", "1234");
            diary.setPassword("5678");

            assertEquals("5678", diary.getPassword());
        }


        @Test
        public void testSetIsLockedUpdatesLockStatus() {
            Diary diary = new Diary("ada", "1234");
            diary.setIslocked(true);

            assertEquals(true, diary.isIslocked());
        }


        @Test
        public void testSetEntriesUpdatesEntries() {
            Diary diary = new Diary("ada", "1234");
            ArrayList<Entry> newEntries = new ArrayList<>();
            newEntries.add(new Entry(1, "Title", "Body"));
            diary.setEntries(newEntries);

            assertEquals(1, diary.getEntries().size());
            assertEquals("Title", diary.getEntries().get(0).getTitle());
        }

        @Test
        public void testLockDiaryLocksDiary() throws Exception {
            Diary diary = new Diary("ada", "1234");
            diary.lockDiary();
            assertEquals(true, diary.isIslocked());
        }
            @Test
            public void testUnlockDiaryUnlocksDiary () throws Exception {
                Diary diary = new Diary("ada", "1234");
                diary.lockDiary();

                diary.unlockDiary("1234");

                assertEquals(false, diary.isIslocked());
            }


            @Test
            public void testCreateEntryAddsEntry () {
                Diary diary = new Diary("ada", "1234");
                diary.createEntry("My Day", "Today was good");

                assertEquals(1, diary.getEntries().size());
                assertEquals(1, diary.getEntries().get(0).getId());
                assertEquals("My Day", diary.getEntries().get(0).getTitle());
                assertEquals("Today was good", diary.getEntries().get(0).getBody());
            }

            @Test
            public void testCreateTwoEntriesGivesDifferentIds () {
                Diary diary = new Diary("ada", "1234");
                diary.createEntry("First", "Body one");
                diary.createEntry("Second", "Body two");

                assertEquals(2, diary.getEntries().size());
                assertEquals(1, diary.getEntries().get(0).getId());
                assertEquals(2, diary.getEntries().get(1).getId());
            }

            @Test
            public void testFindEntryByIdReturnsTrueWhenEntryExists () {
                Diary diary = new Diary("ada", "1234");
                diary.createEntry("My Day", "Today was good");

                assertEquals(true, diary.findEntryById(1));
            }

            @Test
            public void testUpdateEntryUpdatesTitleAndBody() {
                Diary diary = new Diary("ada", "1234");
            }
        }


