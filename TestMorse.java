package Morsekod;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class TestMorse {

    @Test

    public void oneLetter() {
        assertEquals(".-", LogikMorse.textTillMorse("A"));


    }

    @Test
    public void oneWord() {
        assertEquals(".... . .---", LogikMorse.textTillMorse("HEJ"));
    }

    @Test
    public void twoWords() {
        assertEquals(".... . .-.. .-.. ---  .-- --- .-. .-.. -..", LogikMorse.textTillMorse("HELLO WORLD"));


    }
    @Test
    public void OneMorseLetter() {
        assertEquals("H", LogikMorse.morseTillText("...."));
    }

    @Test
    public void OneMorseWord() {
        assertEquals("HEJ", LogikMorse.morseTillText(".... . .---"));
    }

    @Test
    public void TwoMorseWords() {
        assertEquals("HELLO WORLD", LogikMorse.morseTillText(".... . .-.. .-.. ---  .-- --- .-. .-.. -.."));
    }


}
