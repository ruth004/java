package DiaryApp;

import java.util.ArrayList;
import java.util.List;

    public class Diaries {
        private List<Diary> diaries = new ArrayList<>();

        public void add(String username, String password) {
            diaries.add(new Diary(username, password));
        }

        public Diary findByUsername(String username) {
            for (Diary diary : diaries) {
                if (diary.getUsername().equals(username))
                    return diary;
            }
            throw new IllegalArgumentException("Diary not found");
        }

        public void delete(String username, String password) {
            Diary diary = findByUsername(username);
            diary.unlockDiary(password);
            diaries.remove(diary);
        }
    }










