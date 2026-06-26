package decrypt.vocabulary;

public class VocabularyFactory {
    private VocabularyFactory() {
    }

    public static Vocabulary create(String vocabularyName) {
        if (vocabularyName == null)
            throw new IllegalArgumentException("Название алфавита не может быть null");
        if (vocabularyName.equals("EN"))
            return new EnglishVocabulary();
        if (vocabularyName.equals("RU"))
            return new RussianVocabulary();

        throw new IllegalArgumentException("Название алфавита должно быть RU или EN");
    }
}
