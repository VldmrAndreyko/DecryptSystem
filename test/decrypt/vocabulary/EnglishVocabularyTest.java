package decrypt.vocabulary;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnglishVocabularyTest {

    private Vocabulary vocabulary = new EnglishVocabulary();

    @Test
    public void testAmountOfLettersIs26() {
        assertEquals(26, vocabulary.getTotalLetters());
    }
    @Test
    public void testReturnCorrectLetterByIndex() {
        assertEquals('z', vocabulary.getLetterByIndex(25));
    }
    @Test
    public void testReturnCorrectIndexByLetter() {
        assertEquals(25, vocabulary.getIndexOfLetter('z'));
    }
    @Test
    public void testLetterIsUpperCase() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getIndexOfLetter('A'));
    }
    @Test
    public void testIndexIsOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getLetterByIndex(52));
    }
    @Test
    public void testLetterIsNotInVocabulary() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getIndexOfLetter('ж'));
    }
}