package test;
import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterFrequency {

	public static Map<Character, Integer> countCharacters(String input) {
        Map<Character, Integer> freqMap = new LinkedHashMap<>();

        if (input == null || input.isEmpty()) {
            return freqMap;
        }

        for (char c : input.toCharArray()) {
            if (Character.isWhitespace(c)) {
                continue;
            }
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
          //  freqMap.put(c, 1);
        }

        return freqMap;
    }
}
