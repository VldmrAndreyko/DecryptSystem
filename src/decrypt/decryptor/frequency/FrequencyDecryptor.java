package decrypt.decryptor.frequency;

import decrypt.decryptor.Decryptor;
import decrypt.substitutor.Substitution;
import decrypt.vocabulary.Vocabulary;

import java.util.*;

public class FrequencyDecryptor implements Decryptor {
    Vocabulary vocabulary;

    public FrequencyDecryptor(Vocabulary vocabulary) {
        if (vocabulary == null)
            throw new IllegalArgumentException("Vocabulary не может быть равен null");

        this.vocabulary = vocabulary;
    }

    @Override
    public List<Substitution> decrypt(String data) {
        // NOTE: Запрещается менять реализацию этого метода!
        FrequencyAnalysisResult frequencyAnalysisResult = FrequencyAnalysis.computeCharacterFrequencies(data);
        List<Substitution> substitutions = createSubstitutions(frequencyAnalysisResult);
        return Collections.unmodifiableList(substitutions);
    }

    private List<Substitution> createSubstitutions(FrequencyAnalysisResult frequencyAnalysisResult) {
        if (frequencyAnalysisResult == null)
            throw new IllegalArgumentException("frequencyAnalysisResult не может быть равен null");


        List <Substitution> substitutions = new ArrayList<>();

        Map <Character, Integer> charToFrequency = new HashMap<>();
        List <Character> letters = new ArrayList<>(vocabulary.getLetters());
        List <Character> freq = vocabulary.getLettersOrderedByFrequency();

        for (int i = 0; i < letters.size(); i++){
            char letter = letters.get(i);
            int letter_freq = frequencyAnalysisResult.getNumberOfAppearances(letter);
            charToFrequency.put(letter, letter_freq);
        }

        boolean swapped = true;
        while (swapped) {
            swapped = false;
            for (int i = 0; i < letters.size() - 1; i++) {
                char c1 = letters.get(i);
                char c2 = letters.get(i + 1);
                int freq1 = charToFrequency.get(c1);
                int freq2 = charToFrequency.get(c2);

                if (freq2 > freq1) {
                    letters.set(i, c2);
                    letters.set(i + 1, c1);
                    swapped = true;
                } else if (freq1 == freq2) {
                    if (vocabulary.getIndexOfLetter(c1) > vocabulary.getIndexOfLetter(c2)) {
                        letters.set(i, c2);
                        letters.set(i + 1, c1);
                        swapped = true;
                    }
                }
            }
        }

        for (int i = 0; i < letters.size(); i++)
            substitutions.add(new Substitution(letters.get(i), freq.get(i)));


        return substitutions;

    }
}
