package decrypt.decryptor.frequency;

import java.util.HashMap;
import java.util.Map;

public class FrequencyAnalysis {
    private FrequencyAnalysis() {
    }

    public static FrequencyAnalysisResult computeCharacterFrequencies(String data) {
        if (data == null)
            throw new IllegalArgumentException("Исходная строка не может быть равна null");

        Map <Character, Integer> charToFrequency = new HashMap<>();

        for (int i = 0; i < data.length(); i++){
            char letter = data.charAt(i);

            if (Character.isLetter(letter))
                letter = Character.toLowerCase(letter);

            if (charToFrequency.containsKey(letter))
                charToFrequency.put(letter, charToFrequency.get(letter) + 1);
            else
                charToFrequency.put(letter, 1);
        }

        return new FrequencyAnalysisResult(charToFrequency);
    }
}
