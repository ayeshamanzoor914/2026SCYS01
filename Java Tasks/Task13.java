import java.util.Scanner;
class Task13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd n (at least 3): ");
        int n = sc.nextInt();
        if (n < 3 || n % 2 == 0) {
            System.out.println("n must be odd and at least 3.");
            return;
        }

        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int spaces = (i <= mid) ? mid - i : i - mid;
            int stars = n - 2 * spaces;
            for (int j = 0; j < spaces; j++) System.out.print(" ");
            for (int j = 0; j < stars; j++) {
                if (j == 0 || j == stars - 1) System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
}