package DiaryApp.src;

import java.util.ArrayList;

public class Diary {
    private String username;
    private String password;
    private boolean islocked;
    private ArrayList<Entry> entries = new ArrayList<>();
    private int idCounter = 1;

    public Diary(String username, String password) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        this.username = username;
        this.password = password;
        this.islocked = false;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        this.password = password;
    }

    public boolean isIslocked() {
        return islocked;
    }

    public void setIslocked(boolean islocked) {
        this.islocked = islocked;
    }

    public ArrayList<Entry> getEntries() {
        return entries;
    }

    public void setEntries(ArrayList<Entry> entries) {
        if (entries == null) {
            throw new IllegalArgumentException("Entries cannot be null");
        }

        this.entries = entries;
    }

    public void unlockDiary(String password) throws Exception {

        if (!islocked) {
            throw new IllegalStateException("Diary is already unlocked");
        }

        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Password is incorrect");
        }

        this.islocked = false;
    }

    public void lockDiary() {

        if (islocked) {
            throw new IllegalStateException("Diary is already locked");
        }

        this.islocked = true;
    }

    public void createEntry(String title, String body) {

        if (islocked) {
            throw new IllegalStateException("Cannot create entry. Diary is locked");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Entry title cannot be empty");
        }

        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Entry body cannot be empty");
        }

        Entry entry = new Entry(idCounter++, title, body);
        entries.add(entry);
    }

    public boolean findEntryById(int id) {

        if (islocked) {
            throw new IllegalStateException("Cannot find entry. Diary is locked");
        }

        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return true;
            }
        }

        throw new IllegalArgumentException("Entry does not exist");
    }

    public void updateEntry(int id, String title, String body) {

        if (islocked) {
            throw new IllegalStateException("Cannot update entry. Diary is locked");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }

        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Body cannot be empty");
        }

        for (Entry entry : entries) {
            if (entry.getId() == id) {
                entry.setTitle(title);
                entry.setBody(body);
                return;
            }
        }

        throw new IllegalArgumentException("Entry does not exist");
    }

    public void deleteEntry(int id) {

        if (islocked) {
            throw new IllegalStateException("Cannot delete entry. Diary is locked");
        }

        for (int i = 0; i < entries.size(); i++) {

            if (entries.get(i).getId() == id) {
                entries.remove(i);
                return;
            }
        }

        throw new IllegalArgumentException("Entry does not exist");
    }
}