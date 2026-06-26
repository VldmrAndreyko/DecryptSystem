package decrypt.decryptor.frequency;

import decrypt.decryptor.Decryptor;
import decrypt.substitutor.Substitution;
import decrypt.vocabulary.EnglishVocabulary;
import decrypt.vocabulary.Vocabulary;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FrequencyDecryptorTest {
    @Test
    public void testFrequencyDecryptorIsCorrect() {
        Vocabulary vocabulary = new EnglishVocabulary();
        Decryptor decryptor = new FrequencyDecryptor(vocabulary);

        List<Substitution> substitutions = decryptor.decrypt("HeLlo!");

        char testLetter = 'a';
        for (Substitution s : substitutions) {
            if (s.getOldLetter() == 'l') {
                testLetter = s.getNewLetter();
                break;
            }
        }
        assertEquals('e', testLetter);
    }
}