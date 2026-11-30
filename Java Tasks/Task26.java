import java.util.Scanner;
class Task26{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < s.length(); start++) {
            boolean[] seen = new boolean[Character.MAX_VALUE + 1];
            for (int end = start; end < s.length(); end++) {
                char ch = s.charAt(end);
                if (seen[ch]) break;
                seen[ch] = true;
                int length = end - start + 1;
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = start;
                }
            }
        }

        System.out.println("Longest substring = " +
                s.substring(bestStart, bestStart + bestLength));
        System.out.println("Length = " + bestLength);
    }
}