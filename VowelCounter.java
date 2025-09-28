public class VowelCounter {

    public static int countVowels(String input) {
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < input.length(); i++) {
            if (vowels.indexOf(input.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String testString = "Hello World";
        int vowelCount = countVowels(testString);
        System.out.println("String: " + testString);
        System.out.println("Vowel count: " + vowelCount);
    }
}