package Morsekod;


import java.util.Scanner;

public class MorseMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("-- Morsekod - Engelska---");
            System.out.println("1 - Text till morsekod");
            System.out.println("2 - Morsekod till text");
            System.out.println("q -  Avsluta");
            System.out.print("Val: ");

            String val = scanner.nextLine().trim();

            if (val.equalsIgnoreCase("q")) {
                System.out.println("Program avslutat");
                break;
            }

            try {
                if (val.equals("1")) {
                    System.out.print("Skriv en text: ");
                    String text = scanner.nextLine();
                    String morse = LogikMorse.textTillMorse(text);
                    System.out.println("Morsekod texten du skrev: " + morse);



                } else if (val.equals("2")) {
                    System.out.println("");
                    System.out.println("Skriv morsekod med mellanslag mellan bokstäver och dubbel mellanslag mellan ord:");
                    String morse = scanner.nextLine();
                    String text = LogikMorse.morseTillText(morse);
                    System.out.println("Du har skrivit: " + text);
                    System.out.println("");
                } else {
                   System.out.println("Fel: ogiltigt menyval.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
