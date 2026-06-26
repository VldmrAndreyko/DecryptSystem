package decrypt.vocabulary;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RussianVocabularyTest {
    private Vocabulary vocabulary = new RussianVocabulary();

    @Test
    public void testAmountOfLettersIs33() {
        assertEquals(33, vocabulary.getTotalLetters());
    }
    @Test
    public void testReturnCorrectLetterByIndex() {
        assertEquals('я', vocabulary.getLetterByIndex(32));
    }
    @Test
    public void testReturnCorrectIndexByLetter() {
        assertEquals(6, vocabulary.getIndexOfLetter('ё'));
    }
    @Test
    public void testLetterIsUpperCase() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getIndexOfLetter('Р'));
    }
    @Test
    public void testIndexIsOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getLetterByIndex(67));
    }
    @Test
    public void testLetterIsNotInVocabulary() {
        assertThrows(IllegalArgumentException.class, () -> vocabulary.getIndexOfLetter('z'));
    }
}