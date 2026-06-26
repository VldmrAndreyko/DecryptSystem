package decrypt.decryptor.frequency;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FrequencyAnalysisTest {
    @Test
    public void testCountFrequenciesCorrectly() {
        FrequencyAnalysisResult result = FrequencyAnalysis.computeCharacterFrequencies("abcB!Zbv!");

        assertEquals(1, result.getNumberOfAppearances('a'));
        assertEquals(3, result.getNumberOfAppearances('b'));
        assertEquals(2, result.getNumberOfAppearances('!'));
        assertEquals(1, result.getNumberOfAppearances('z'));
    }
    @Test
    public void testCountFrequenciesCorrectlyForMissingChar() {
        FrequencyAnalysisResult result = FrequencyAnalysis.computeCharacterFrequencies("abc!Zbv!");

        assertEquals(0, result.getNumberOfAppearances('r'));
    }
    @Test
    public void testLetterInUpperCase() {
        FrequencyAnalysisResult result = FrequencyAnalysis.computeCharacterFrequencies("abc");

        assertThrows(IllegalArgumentException.class, () -> result.getNumberOfAppearances('A'));
    }
}