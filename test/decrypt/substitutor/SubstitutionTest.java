package decrypt.substitutor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubstitutionTest {
    @Test
    public void testCreateCorrectSubstitution() {
        Substitution substitution = new Substitution('a', 'b');
        assertEquals('a', substitution.getOldLetter());
        assertEquals('b', substitution.getNewLetter());
    }

    @Test
    public void testUpperCaseLetter() {
        assertThrows(IllegalArgumentException.class, () -> new Substitution('A', 'B'));
    }
}