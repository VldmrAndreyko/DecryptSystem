package decrypt.decryptor.frequency;

import java.util.HashMap;
import java.util.Map;

public class FrequencyAnalysisResult {
    private Map <Character, Integer> charToFrequency;

    public FrequencyAnalysisResult(Map<Character, Integer> charToFrequency){
            if (charToFrequency == null)
                throw new IllegalArgumentException("charToFrequency не может быть равен null");


            this.charToFrequency = new HashMap<>();

            for (Map.Entry<Character, Integer> entry: charToFrequency.entrySet()){
                char c = entry.getKey();
                int freq = entry.getValue();

                if (Character.isLetter(c) && !Character.isLowerCase(c))
                    throw new IllegalArgumentException("Буква должна быть в нижнем регистре");

                this.charToFrequency.put(c, freq);
            }


    }

    public int getNumberOfAppearances(char c){
        if (Character.isLetter(c) && !Character.isLowerCase(c))
            throw new IllegalArgumentException("Буква должна быть в нижнем регистре");

        if (charToFrequency.containsKey(c))
            return charToFrequency.get(c);
        else
            return 0;
    }
}
