import java.util.Scanner;
class Task28 {
    static long moves = 0;

    static void hanoi(int n, char from, char helper, char to) {
        if (n == 0) return;
        hanoi(n - 1, from, to, helper);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        moves++;
        hanoi(n - 1, helper, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of disks: ");
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Choose n from 0 to 20 to keep output manageable.");
            return;
        }
        hanoi(n, 'A', 'B', 'C');
        long expected = (1L << n) - 1;
        System.out.println("Moves printed = " + moves);
        System.out.println("Expected 2^n - 1 = " + expected);
        System.out.println("Verified = " + (moves == expected));
    }
}