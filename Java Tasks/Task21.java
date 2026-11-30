import java.util.Scanner;
class Task21 {
    static String compress(String s) {
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            int count = 0;
            while (i < s.length() && s.charAt(i) == ch) {
                count++;
                i++;
            }
            out.append(ch).append(count);
        }
        return out.toString();
    }

    // Assumes the original text contains no digits, so digits after a letter are counts.
    static String decompress(String s) {
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i++);
            int count = 0;
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                count = count * 10 + (s.charAt(i) - '0');
                i++;
            }
            for (int j = 0; j < count; j++) out.append(ch);
        }
        return out.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string (no digits): ");
        String s = sc.nextLine();
        String packed = compress(s);
        System.out.println("Compressed = " + packed);
        System.out.println("Decompressed = " + decompress(packed));
    }
}