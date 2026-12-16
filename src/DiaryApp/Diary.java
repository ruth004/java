package DiaryApp;

import java.util.ArrayList;

public class Diary {
    private String username;
    private String password;
    private boolean islocked;
    private ArrayList<Entry> entries = new ArrayList<>();
    private int idCounter = 1;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.islocked = false;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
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
        this.entries = entries;
    }

    public void unlockedDiary(String password) {
        unlockDiary(password);
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            this.islocked = false;
        }
    }

    public void lockDiary() {
        this.islocked = true;
    }

    public void createEntry(String title, String body) {
        if (islocked) {
            return;
        }
        Entry entry = new Entry(idCounter++, title, body);
        entries.add(entry);
    }

    public boolean findEntryById(int id) {
        if (islocked) {
            return false;
        }
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public void updateEntry(int id, String title, String body) {
        if (islocked) {
            return;
        }
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                entry.setTitle(title);
                entry.setBody(body);
                }
        }
    }

    public void deleteEntry(int id) {
        if (islocked) {
            return;
        }
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).getId() == id) {
                entries.remove(i);
            }
        }
    }
}
