
package datastructure;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyLinkedListTest {

    @Test
    public void shouldStartWithAnEmptyList() {
        MyLinkedList linkedList = new MyLinkedList();

        assertTrue(linkedList.isListEmpty());
    }

    @Test
    public void shouldAddAnElementToTheEnd() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);

        assertEquals(15, linkedList.getElementAtIndex(0));
    }

    @Test
    public void shouldAddAnElementAtTheBeginning() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(25);
        linkedList.addElementAtBeginning(15);

        assertEquals(15, linkedList.getElementAtIndex(0));
    }

    @Test
    public void shouldAddAnElementAtASpecificIndex() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(35);

        linkedList.addElementAtIndex(1, 25);

        assertEquals(25, linkedList.getElementAtIndex(1));
    }

    @Test
    public void shouldGetAnElementAtASpecificIndex() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);

        assertEquals(25, linkedList.getElementAtIndex(1));
    }

    @Test
    public void shouldUpdateAnElementAtASpecificIndex() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);

        linkedList.updateElementAtIndex(0, 55);

        assertEquals(55, linkedList.getElementAtIndex(0));
    }

    @Test
    public void shouldRemoveTheFirstElement() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);

        int removedElement = linkedList.removeFirstElement();

        assertEquals(15, removedElement);
        assertEquals(25, linkedList.getElementAtIndex(0));
    }

    @Test
    public void shouldRemoveTheLastElement() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);

        int removedElement = linkedList.removeLastElement();

        assertEquals(25, removedElement);
        assertEquals(1, linkedList.getListSize());
    }

    @Test
    public void shouldRemoveAnElementAtASpecificIndex() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);
        linkedList.addElement(35);

        int removedElement = linkedList.removeElementAtIndex(1);

        assertEquals(25, removedElement);
        assertEquals(35, linkedList.getElementAtIndex(1));
    }

    @Test
    public void shouldCheckWhetherAnElementExists() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(45);

        assertTrue(linkedList.containsElement(45));
        assertFalse(linkedList.containsElement(55));
    }

    @Test
    public void shouldReturnTheCorrectSize() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);
        linkedList.addElement(35);

        assertEquals(3, linkedList.getListSize());
    }

    @Test
    public void shouldClearAllElements() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(15);
        linkedList.addElement(25);

        linkedList.clearAllElements();

        assertTrue(linkedList.isListEmpty());
        assertEquals(0, linkedList.getListSize());
    }

    @Test
    public void shouldDisplayElementsWithoutThrowingAnException() {
        MyLinkedList linkedList = new MyLinkedList();

        linkedList.addElement(45);

        assertDoesNotThrow(() -> linkedList.displayElements());
    }
}