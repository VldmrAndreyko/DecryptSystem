package decrypt.substitutor;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SubstitutorTest {
    @Test
    public void testStringIsNull() {
        Substitutor substitutor = new Substitutor(List.of());
        assertThrows(IllegalArgumentException.class, () -> substitutor.substitute(null));
    }

    @Test
    public void testSeveralOldLetters() {
        Substitution substitution1 = new Substitution('a', 'b');
        Substitution substitution2 = new Substitution('a', 'c');
        assertThrows(IllegalArgumentException.class, () -> new Substitutor(List.of(substitution1, substitution2)));
    }

    @Test void testSubstituteIsCorrect(){
        Substitutor substitutor = new Substitutor(List.of(new Substitution('x', 'y'), new Substitution('z', 'v')));
        assertEquals("YyVVOvvv!ab", substitutor.substitute("XxZVOzzz!ab"));
    }
}