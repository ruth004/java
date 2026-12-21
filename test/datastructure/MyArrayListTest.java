package datastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

    import java.util.ArrayList;

    import static org.junit.jupiter.api.Assertions.*;

    public class MyArrayListTest {
        private ArrayList names;
        @BeforeEach
        public void startWith() {
            names = new ArrayList();
        }
        @Test
        public void testThat_NewListIsEmpty() {
            assertTrue(names.isEmpty());
            assertEquals(0, names.size());
        }

        @Test
        public void testThat_YouCanAddAName() {
            names.add("Jayda");
            assertFalse(names.isEmpty());
            assertEquals(1, names.size());
            assertEquals("Jayda", names.get(0));
        }

        @Test
        public void testThat_NamesStayInTheOrderTheyWereAdded() {
            names.add("Jayda");
            names.add("Jahson");
            names.add("Jahzeal");
            assertEquals("Jayda", names.get(0));
            assertEquals("Jahson", names.get(1));
            assertEquals("Jahzeal", names.get(2));
        }

        @Test
        public void testThat_YouCanAddMoreThanFourValues() {
            String[] letters = {"Eli", "Sophia", "Nico", "Tega", "Chiamaka"};

            for (int index = 0; index < letters.length; index++) {
                names.add(letters[index]);
            }

            assertEquals(5, names.size());
            assertEquals("Eli", names.get(0));
            assertEquals("Chiamaka", names.get(5));
        }

        @Test
        public void testThat_GetWithInvalidIndexThrows() {
            assertThrows(IndexOutOfBoundsException.class, () -> names.get(0));
            names.add("Jayda");
            assertThrows(IndexOutOfBoundsException.class, () -> names.get(-1));
            assertThrows(IndexOutOfBoundsException.class, () -> names.get(1));
        }
        @Test
        public void testThat_AddAtIndexShiftsLaterNamesToTheRight() {
            names.add("Eli");
            names.add("Nico");
            names.add(1, "Sophia");
            assertEquals(3, names.size());
            assertEquals("Eli", names.get(0));
            assertEquals("Sophia", names.get(1));
            assertEquals("Nico", names.get(2));
        }
        @Test
        public void testThat_AddAtIndexEqualToSizeAppends() {
            names.add("Eli");
            names.add(1, "Sophia");
            assertEquals("Sophia", names.get(1));
        }

        @Test
        public void testThat_AddAtIndexWorksWhenTheArrayIsAlreadyFull() {
            names.add("Eli");
            names.add("Sophia");
            names.add("Nico");
            names.add("Tega");
            names.add(0, "Chiamaka");
            assertEquals(5, names.size());
            assertEquals("Chiamaka", names.get(0));
            assertEquals("Tega", names.get(4));
        }

        @Test
        public void testThat_RemovedSlotCannotBeReadAnymore() {
            names.add("Tega");
            names.remove(0);
            assertThrows(IndexOutOfBoundsException.class, () -> names.get(0));
        }

        @Test
        public void testThat_IndexOfAndContainsFindNames() {
            names.add("Jayda");
            names.add("Jahson");
            assertEquals(1, names.indexOf("Jahson"));
            assertEquals(-1, names.indexOf("Jahdiel"));
            assertTrue(names.contains("Jayda"));
            assertFalse(names.contains("Jahdiel"));
        }

        @Test
        public void testThat_ListAllowsDuplicatesAndNull() {
            names.add(null);
            names.add("Eli");
            names.add("Eli");
            assertEquals(3, names.size());
            assertTrue(names.contains(null));
            assertEquals(1, names.indexOf("Ade"));
        }
    }

