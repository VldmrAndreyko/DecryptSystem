package decrypt.decryptor.frequency;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FrequencyAnalysisResultTest {
    @Test
    public void testFrequencyIsCorrect() {
        Map<Character, Integer> charToFrequency = new HashMap<>();
        charToFrequency.put('z', 67);

        FrequencyAnalysisResult result = new FrequencyAnalysisResult(charToFrequency);

        assertEquals(67, result.getNumberOfAppearances('z'));
    }
    @Test
    public void testFrequencyIsCorrectForMissedLetter() {
        Map<Character, Integer> charToFrequency = new HashMap<>();
        charToFrequency.put('z', 67);

        FrequencyAnalysisResult result = new FrequencyAnalysisResult(charToFrequency);

        assertEquals(0, result.getNumberOfAppearances('a'));
    }
    @Test
    public void testLetterInUpperCase() {
        Map<Character, Integer> charToFrequency = new HashMap<>();
        charToFrequency.put('z', 67);

        FrequencyAnalysisResult result = new FrequencyAnalysisResult(charToFrequency);

        assertThrows(IllegalArgumentException.class, () -> result.getNumberOfAppearances('Z'));
    }
    @Test
    public void testLetterInUpperCaseInMap() {
        Map<Character, Integer> charToFrequency = new HashMap<>();
        charToFrequency.put('Z', 67);

        assertThrows(IllegalArgumentException.class, () -> new FrequencyAnalysisResult(charToFrequency));
    }
}