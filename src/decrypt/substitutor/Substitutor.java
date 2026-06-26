package decrypt.substitutor;

import java.util.ArrayList;
import java.util.List;

public class Substitutor {
    private List<Substitution> substitutions;
    public Substitutor(List<Substitution> substitutions){
            this.substitutions = new ArrayList<Substitution>(substitutions);

            for (int i = 0; i < this.substitutions.size(); i++){
                for (int j = i + 1; j < this.substitutions.size(); j++){
                    if (this.substitutions.get(i).getOldLetter() == this.substitutions.get(j).getOldLetter())
                        throw new IllegalArgumentException("Для каждой буквы алфавита может быть только одно значение для замены");
                }
            }
    }

    public String substitute(String data){
        String result = "";

        if (data == null)
            throw new IllegalArgumentException("Исходная строка не может быть равна null");

        for (int i = 0; i < data.length(); i++){
            char letter = data.charAt(i);
            char letter_lower = Character.toLowerCase(letter);
            boolean found = false;

            for (int j = 0; j < substitutions.size(); j++){
                if (substitutions.get(j).getOldLetter() == letter_lower) {
                    if (!Character.isUpperCase(letter))
                        result += substitutions.get(j).getNewLetter();
                    else
                        result += Character.toUpperCase(substitutions.get(j).getNewLetter());

                    found = true;
                    break;
                }
            }

            if (!found)
                result += letter;

        }

        return result;
    }
}
