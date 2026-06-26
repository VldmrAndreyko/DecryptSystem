package decrypt.decryptor.rot;

import decrypt.substitutor.Substitution;
import decrypt.vocabulary.EnglishVocabulary;
import decrypt.vocabulary.Vocabulary;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RotNDecryptorTest {
    @Test
    public void testShiftLetters(){
        Vocabulary vocabulary = new EnglishVocabulary();
        RotNDecryptor decryptor = new RotNDecryptor(3, vocabulary);

        List<Substitution> substitutions = decryptor.decrypt("");

        assertEquals('d', substitutions.get(0).getNewLetter());
        assertEquals('e', substitutions.get(1).getNewLetter());
        assertEquals('f', substitutions.get(2).getNewLetter());
    }
    @Test
    public void testShiftLettersAroundTheVocabulary(){
        Vocabulary vocabulary = new EnglishVocabulary();
        RotNDecryptor decryptor = new RotNDecryptor(1, vocabulary);

        List<Substitution> substitutions = decryptor.decrypt("");

        assertEquals('a', substitutions.get(25).getNewLetter());
    }

}