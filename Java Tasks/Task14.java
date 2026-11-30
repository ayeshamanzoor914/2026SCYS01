import java.util.Scanner;
class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.nextLine().toLowerCase();
        System.out.print("Enter second string: ");
        String b = sc.nextLine().toLowerCase();

        // Ignore spaces and punctuation; compare letters/digits by frequency.
        int[] count = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (Character.isLetterOrDigit(ch)) count[ch]++;
        }
        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);
            if (Character.isLetterOrDigit(ch)) count[ch]--;
        }

        boolean anagram = true;
        for (int value : count) {
            if (value != 0) {
                anagram = false;
                break;
            }
        }
        System.out.println(anagram ? "Anagrams" : "Not anagrams");
    }
}