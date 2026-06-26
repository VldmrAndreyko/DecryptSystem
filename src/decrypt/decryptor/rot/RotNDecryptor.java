package decrypt.decryptor.rot;

import decrypt.decryptor.Decryptor;
import decrypt.substitutor.Substitution;
import decrypt.vocabulary.Vocabulary;

import java.util.ArrayList;
import java.util.List;

public class RotNDecryptor implements Decryptor {

    private int shift;
    private Vocabulary vocabulary;

    public RotNDecryptor(int n, Vocabulary vocabulary) {
        if (vocabulary == null)
            throw new IllegalArgumentException("Vocabulary не может быть равен null");

        this.shift = n;
        this.vocabulary = vocabulary;
    }


    @Override
    public List<Substitution> decrypt(String data) {

        if (data == null)
            throw new IllegalArgumentException("Зашифрованная строка не может быть равна null");

        ArrayList<Substitution> result = new ArrayList<>();


        for (int i = 0; i < vocabulary.getTotalLetters(); i++){
            char oldLetter = vocabulary.getLetterByIndex(i);
            int newIndex = (i + shift) % vocabulary.getTotalLetters();

            if (newIndex < 0)
                newIndex += vocabulary.getTotalLetters();

            char newLetter = vocabulary.getLetterByIndex(newIndex);
            result.add(new Substitution(oldLetter, newLetter));
        }

        return result;
    }
}
