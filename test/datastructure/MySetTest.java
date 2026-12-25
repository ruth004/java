package datastructure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MySetTest {

        @Test
        public void testIfTheMySetIsEmpty() {
            MySet mySet = new MySet();

            assertTrue(mySet.isSetEmpty());
        }

        @Test
        public void testAddElement() {
            MySet mySet = new MySet();

            mySet.addElement(10);

            assertTrue(mySet.containsElement(10));
        }

        @Test
        public void testAddThreeElements() {
            MySet mySet = new MySet();

            mySet.addElement(5);
            mySet.addElement(10);
            mySet.addElement(15);

            assertEquals(3, mySet.getSetSize());
        }

        @Test
        public void testAddTwoElements() {
            MySet mySet = new MySet();

            mySet.addElement(20);
            mySet.addElement(10);

            assertEquals(2, mySet.getSetSize());
        }

        @Test
        public void testCanAddTwoRemoveOneElement() {
            MySet mySet = new MySet();

            mySet.addElement(10);
            mySet.addElement(15);

            mySet.removeElement(10);

            assertEquals(1, mySet.getSetSize());
        }
    }

