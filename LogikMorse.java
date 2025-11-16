package Morsekod;

import java.util.HashMap;

public class LogikMorse {


    // Två mappar: en för text → morse, och en för morse → text
    private static final HashMap<Character, String> tillMorse = new HashMap<>();
    private static final HashMap<String, Character> tillText = new HashMap<>();

    static {
        tillMorse.put('A', ".-");
        tillMorse.put('B', "-...");
        tillMorse.put('C', "-.-.");
        tillMorse.put('D', "-..");
        tillMorse.put('E', ".");
        tillMorse.put('F', "..-.");
        tillMorse.put('G', "--.");
        tillMorse.put('H', "....");
        tillMorse.put('I', "..");
        tillMorse.put('J', ".---");
        tillMorse.put('K', "-.-");
        tillMorse.put('L', ".-..");
        tillMorse.put('M', "--");
        tillMorse.put('N', "-.");
        tillMorse.put('O', "---");
        tillMorse.put('P', ".--.");
        tillMorse.put('Q', "--.-");
        tillMorse.put('R', ".-.");
        tillMorse.put('S', "...");
        tillMorse.put('T', "-");
        tillMorse.put('U', "..-");
        tillMorse.put('V', "...-");
        tillMorse.put('W', ".--");
        tillMorse.put('X', "-..-");
        tillMorse.put('Y', "-.--");
        tillMorse.put('Z', "--..");

        // Skapa omvänd mapp automatiskt (morse → text)
        for (HashMap.Entry<Character, String> entry : tillMorse.entrySet()) {
            tillText.put(entry.getValue(), entry.getKey());
        }
    }

    // Översätt text till morsekod
    public static String textTillMorse(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Du måste skriva text.");
        }

        StringBuilder resultat = new StringBuilder();

        for (char i : text.toUpperCase().toCharArray()) {
            if (i == ' ') {
                resultat.append(" ");
            } else if (tillMorse.containsKey(i)) {
                resultat.append(tillMorse.get(i)).append(" ");
            } else {
                // Felhantering 1 – tecken som inte stöds
                throw new IllegalArgumentException("Detta tecken; '" + i + "' ,stöds inte.");
            }
        }

        return resultat.toString().trim();
    }

    // Översätt morsekod till text
    public static String morseTillText(String morse) {
        if (morse == null || morse.isEmpty()) {
            throw new IllegalArgumentException("Du måste skriva morsekod.");
        }

        StringBuilder resultat = new StringBuilder();
        String[] delar = morse.trim().split(" ");

        for (String i : delar) {
            if (i.isEmpty()) {
                resultat.append(' ');
            } else if (tillText.containsKey(i)) {
                resultat.append(tillText.get(i));
            } else {
                // Felhantering 2 – ogiltig morsekod
                throw new IllegalArgumentException("Ogiltig morsekod: " + i);
            }
        }
        return resultat.toString();
    }
}

