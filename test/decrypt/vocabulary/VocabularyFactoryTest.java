package decrypt.vocabulary;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VocabularyFactoryTest {
    @Test
    public void testVocabularyNameIsNull() {
        assertThrows(IllegalArgumentException.class, () -> VocabularyFactory.create(null));
    }

    @Test
    public void testVocabularyNameIsUnknown() {
        assertThrows(IllegalArgumentException.class, () -> VocabularyFactory.create("RE"));
    }

    @Test
    public void testVocabularyNameIsEN() {
        assertEquals(EnglishVocabulary.class, VocabularyFactory.create("EN").getClass());
    }
    @Test
    public void testVocabularyNameIsRU() {
        assertEquals(RussianVocabulary.class, VocabularyFactory.create("RU").getClass());
    }
}