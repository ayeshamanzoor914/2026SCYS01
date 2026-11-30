import java.util.Scanner;
class Task22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (numbers are from 1 to n): ");
        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("n must be at least 1.");
            return;
        }

        System.out.println("Enter " + (n - 1) + " numbers, with one missing:");
        long actualSum = 0;
        for (int i = 0; i < n - 1; i++) actualSum += sc.nextInt();

        long expectedSum = (long) n * (n + 1) / 2;
        System.out.println("Missing number = " + (expectedSum - actualSum));
    }
}