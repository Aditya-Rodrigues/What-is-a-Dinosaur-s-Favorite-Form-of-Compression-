package huffman;

import java.util.HashMap;
import java.util.Map;

public class FrequencyTable {
    private Map<Character, Integer> freqMap;

    public FrequencyTable() {
        freqMap = new HashMap<>();
    }

    public void add(char c) {
        freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
    }

    public Map<Character, Integer> getMap() {
        return freqMap;
    }
}