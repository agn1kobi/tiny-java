package tiny;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static tiny.P02CountWord.countWord;

import org.junit.jupiter.api.Test;

class P02CountWordTest {

    @Test
    void countsTwo() {
        assertEquals(2, countWord("the cat saw the dog", "the"));
    }

    @Test
    void countsOne() {
        assertEquals(1, countWord("the cat saw the dog", "dog"));
    }

    @Test
    void countsZeroWhenMissing() {
        assertEquals(0, countWord("the cat saw the dog", "bird"));
    }

    @Test
    void ignoresCase() {
        assertEquals(3, countWord("Go go GO", "go"));
    }

    @Test
    void doesNotCountPartsOfLongerWords() {
        assertEquals(1, countWord("cat concatenate cats", "cat"));
    }
}
