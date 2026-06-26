package decrypt.vocabulary;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EnglishVocabulary implements Vocabulary {

    private char[] lettersArray;
    private ArrayList<Character> lettersByFrequency;


    public EnglishVocabulary() {
        lettersArray = new char[] {'a','b','c','d','e','f','g','h','i','j','k','l','m',
                'n','o','p','q','r','s','t','u','v','w','x','y','z'};
        lettersByFrequency = new ArrayList<>();
        char[] freq = {'e','t','a','o','h','i','n','s','r','d','l','u','m','w','c','f',
                'g','y','p','b','v','k','x','j','q','z'};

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
        if (index < 0 || index > 25)
            throw new IllegalArgumentException("Нет буквы с таким индексом");

        return lettersArray[index];
    }
}
