package datastructure;
import java.util.HashMap;
import java.util.Set;
import java.util.Collection;

    public class Map {

        private HashMap<String, Integer> map;


        public Map() {
            map = new HashMap<>();
        }


        public void addOrUpdateEntry(String key, int value) {
            map.put(key, value);
        }


        public Integer getValueByKey(String key) {
            return map.get(key);
        }


        public Integer removeEntryByKey(String key) {
            return map.remove(key);
        }


        public boolean containsKey(String key) {
            return map.containsKey(key);
        }


        public boolean containsValue(int value) {
            return map.containsValue(value);
        }


        public boolean isMapEmpty() {
            return map.isEmpty();
        }


        public int getMapSize() {
            return map.size();
        }


        public void clearAllEntries() {
            map.clear();
        }


        public Set<String> getAllKeys() {
            return map.keySet();
        }


        public Collection<Integer> getAllValues() {

            return map.values();
        }


        public void displayEntries() {
            System.out.println(map);
        }
    }

