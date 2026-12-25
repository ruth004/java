package datastructure;

import java.util.HashSet;

public class MySet {

    private HashSet<Integer> set;

    public MySet() {
        set = new HashSet<>();
    }

    public void addElement(int element) {
        set.add(element);
    }

    public void removeElement(int element) {
        set.remove(element);
    }

    public boolean containsElement(int element) {
        return set.contains(element);
    }

    public boolean isSetEmpty() {
        return set.isEmpty();
    }

    public int getSetSize() {
        return set.size();
    }

    public void clearAllElements() {
        set.clear();
    }

    public void displayElements() {
        System.out.println(set);
    }
}
