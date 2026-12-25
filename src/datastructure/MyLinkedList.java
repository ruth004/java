package datastructure;

public class MyLinkedList {

    private Node head;
    private int size;

    private class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public MyLinkedList() {
        head = null;
        size = 0;
    }

    public void addElement(int element) {
        Node newNode = new Node(element);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    public void addElementAtBeginning(int element) {
        Node newNode = new Node(element);

        newNode.next = head;
        head = newNode;

        size++;
    }

    public void addElementAtIndex(int index, int element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            addElementAtBeginning(element);
            return;
        }

        Node newNode = new Node(element);
        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        size++;
    }

    public int getElementAtIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    public void updateElementAtIndex(int index, int newElement) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.data = newElement;
    }

    public int removeFirstElement() {
        if (head == null) {
            throw new IndexOutOfBoundsException();
        }

        int removedElement = head.data;
        head = head.next;

        size--;

        return removedElement;
    }

    public int removeLastElement() {
        if (head == null) {
            throw new IndexOutOfBoundsException();
        }

        if (head.next == null) {
            return removeFirstElement();
        }

        Node current = head;

        while (current.next.next != null) {
            current = current.next;
        }

        int removedElement = current.next.data;
        current.next = null;

        size--;

        return removedElement;
    }

    public int removeElementAtIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            return removeFirstElement();
        }

        Node current = head;

        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        int removedElement = current.next.data;
        current.next = current.next.next;

        size--;

        return removedElement;
    }

    public boolean containsElement(int element) {
        Node current = head;

        while (current != null) {
            if (current.data == element) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    public boolean isListEmpty() {
        return head == null;
    }

    public int getListSize() {
        return size;
    }

    public void clearAllElements() {
        head = null;
        size = 0;
    }

    public void displayElements() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }
}






