import java.util.Scanner;

public class CaesarCipher {

    public static String caesarCipher(String text, int shift, String mode) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26; // Ensure shift is within 0-25 range

        if (mode.equalsIgnoreCase("decrypt")) {
            shift = -shift; // Reverse the shift for decryption
        }

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int shiftedChar = (c - base + shift + 26) % 26 + base;
                result.append((char) shiftedChar);
            } else {
                result.append(c); // Non-alphabetic characters remain unchanged
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your message: ");
        String message = sc.nextLine();

        System.out.print("Enter shift value: ");
        int shift = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Type 'encrypt' or 'decrypt': ");
        String mode = sc.nextLine();

        if (!mode.equalsIgnoreCase("encrypt") && !mode.equalsIgnoreCase("decrypt")) {
            System.out.println("Invalid mode! Please choose 'encrypt' or 'decrypt'.");
        } else {
            String output = caesarCipher(message, shift, mode);
            System.out.println("Result: " + output);
        }

        sc.close();
    }
}
