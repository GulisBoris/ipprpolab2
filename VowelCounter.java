import java.util.Scanner;

public class VowelCounter {

    public static int countVowels(String input) {
        int count = 0;
        String vowels = "aeiou";
        String lowerInput = input.toLowerCase();

        for (int i = 0; i < lowerInput.length(); i++) {
            if (vowels.indexOf(lowerInput.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void printStringInfo(String input) {
        System.out.println("Original string: " + input);
        System.out.println("Length: " + input.length());
        System.out.println("Vowel count: " + countVowels(input));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        int vowelCount = countVowels(input);
        System.out.println("String: " + input);
        System.out.println("Vowel count: " + vowelCount);

        scanner.close();
    }
}