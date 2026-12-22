package DiaryApp.test;

import DiaryApp.src.Diaries;
import DiaryApp.src.Diary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class DiariesTest {


        @Test
        public void testAddDiaryAndFindByUsername() {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");

            Diary found = diaries.findByUsername("adama");

            assertNotNull(found);
            assertEquals("adama", found.getUsername());
            assertEquals("2329", found.getPassword());
        }

        @Test
        public void testAddTwoDiariesAndFindSecond() {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");
            diaries.add("amaka", "0906");

            Diary found = diaries.findByUsername("amaka");

            assertNotNull(found);
            assertEquals("amaka", found.getUsername());
            assertEquals("0906", found.getPassword());
        }

        @Test
        public void testFindByUsernameReturnsNullWhenNotExist() {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");

            Diary found = diaries.findByUsername("amaka");

            assertNull(found);
        }

        @Test
        public void testFindByUsernameOnEmptyListReturnsNull() {
            Diaries diaries = new Diaries();

            Diary found = diaries.findByUsername("adama");

            assertNull(found);
        }


        @Test
        public void testDeleteDiaryRemovesIt() throws Exception {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");


            diaries.findByUsername("adama").lockDiary();

            diaries.delete("adama", "2329");

            assertNull(diaries.findByUsername("adama"));
        }

        @Test
        public void testDeleteOneDiaryKeepsOtherDiary() throws Exception {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");
            diaries.add("amaka", "0906");

            diaries.findByUsername("adama").lockDiary();
            diaries.delete("adama", "2329");

            assertNull(diaries.findByUsername("adama"));
            assertNotNull(diaries.findByUsername("amaka"));
        }

        @Test
        public void testDeleteWithWrongPasswordFails() {
            Diaries diaries = new Diaries();
            diaries.add("adama", "2329");
            diaries.findByUsername("adama").lockDiary();

            assertThrows(IllegalArgumentException.class, ()-> diaries.delete("adama", "232"));
        }

    }








