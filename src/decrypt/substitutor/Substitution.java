package decrypt.substitutor;

public class Substitution {
    private char oldLetter;
    private char newLetter;
    public Substitution(char oldLetter, char newLetter){
        if (!Character.isLowerCase(oldLetter) || !Character.isLowerCase(newLetter)){
            throw new IllegalArgumentException("Буквы должны быть в нижнем регистре");
        }
        else {
            this.oldLetter = oldLetter;
            this.newLetter = newLetter;
        }
    }

    public char getOldLetter() { return this.oldLetter; }

    public char getNewLetter() {
        return this.newLetter;
    }
}
