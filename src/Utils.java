public class Utils {
    public static int add(int a, int b) {
        return a + b;
    }

    public static boolean isEven(int number) {
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static int findLargest(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static String reverseString(String text) {
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--){
            reversed = reversed + text.charAt(i);
        }
        return reversed;
    }

    public static int countVowels(String text) {
        int count = 0;

        text = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int result = add(10, 20);
        System.out.println("Sum: " + result);

        System.out.println("Is 10 even? " + isEven(10));
        System.out.println("Is 7 even? " + isEven(7));

        System.out.println("Largest: " + findLargest(25, 40));

        System.out.println("Reversed: " + reverseString("LEARNING JAVA"));

        System.out.println("Vowel count: " + countVowels("Hello World"));
    }
}
