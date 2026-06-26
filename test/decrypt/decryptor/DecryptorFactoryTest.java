package decrypt.decryptor;

import decrypt.decryptor.frequency.FrequencyDecryptor;
import decrypt.decryptor.rot.RotNDecryptor;
import decrypt.vocabulary.EnglishVocabulary;
import decrypt.vocabulary.Vocabulary;
import decrypt.vocabulary.VocabularyFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecryptorFactoryTest {

    Vocabulary vocabulary = new EnglishVocabulary();

    @Test
    public void testVocabularyIsNull() {
        assertThrows(IllegalArgumentException.class, () -> DecryptorFactory.create("FREQ", null));
    }
    @Test
    public void testDecryptorNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> DecryptorFactory.create(null, vocabulary));
    }
    @Test
    public void testDecryptorNameIsFREQ() {
        Vocabulary vocabulary = new EnglishVocabulary();
        assertEquals(FrequencyDecryptor.class, DecryptorFactory.create("FREQ", vocabulary).getClass());
    }
    @Test
    public void testDecryptorNameIsROT() {
        assertEquals(RotNDecryptor.class, DecryptorFactory.create("ROT12", vocabulary).getClass());
    }
    @Test
    public void testShiftIsNotCorrect() {
        assertThrows(IllegalArgumentException.class, () -> DecryptorFactory.create("ROT", vocabulary));
        assertThrows(IllegalArgumentException.class, () -> DecryptorFactory.create("ROTFREQ", vocabulary));
    }
    @Test
    public void testDecryptorNameIsNotCorrect() {
        Vocabulary vocabulary = new EnglishVocabulary();
        assertThrows(IllegalArgumentException.class, () -> DecryptorFactory.create("JAVA", vocabulary));
    }
    @Test
    public void testRotWithNegativeNumber() {
        assertEquals(RotNDecryptor.class, DecryptorFactory.create("ROT-1", vocabulary).getClass());
    }

}