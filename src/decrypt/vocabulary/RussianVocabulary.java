package decrypt.vocabulary;

import java.util.*;

public class RussianVocabulary implements Vocabulary {
    private char[] lettersArray;
    private ArrayList<Character> lettersByFrequency;


    public RussianVocabulary() {
        lettersArray = new char[] {'а','б','в','г','д','е','ё','ж','з','и','й','к','л','м','н','о',
                'п','р','с','т','у','ф','х','ц','ч','ш','щ','ъ','ы','ь','э','ю','я'};
        lettersByFrequency = new ArrayList<>();
        char[] freq = {'о', 'е', 'а', 'н', 'и', 'т',
                'с', 'л', 'в', 'р', 'к', 'м', 'у', 'д', 'п', 'ы', 'я', 'б', 'г', 'з', 'ч', 'ь', 'й', 'х', 'ж', 'ш', 'ю', 'ц', 'э', 'щ', 'ф', 'ъ', 'ё'};

        for (int i = 0; i < freq.length; i++)
            lettersByFrequency.add(freq[i]);

    }

    @Override
    public Set<Character> getLetters() {
        Set<Character> vocabulary = new HashSet<>();
        for (int i = 0; i < lettersArray.length; i++)
            vocabulary.add(lettersArray[i]);

        return vocabulary;
    }

    @Override
    public List<Character> getLettersOrderedByFrequency() {
        return new ArrayList<>(lettersByFrequency);
    }

    @Override
    public int getIndexOfLetter(char c) {
        if (!Character.isLowerCase(c))
            throw new IllegalArgumentException("Буква должна быть в нижнем регистре");

        for (int i = 0; i < lettersArray.length; i++){
            if (lettersArray[i] == c)
                return i;
        }

        throw new IllegalArgumentException("Такой буквы нет в алфавите");
    }

    @Override
    public char getLetterByIndex(int index) {
        if (index < 0 || index > 32)
            throw new IllegalArgumentException("Нет буквы с таким индексом");

        return lettersArray[index];
    }
}
