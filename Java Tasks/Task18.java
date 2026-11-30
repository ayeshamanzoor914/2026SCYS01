import java.util.Scanner;
class Task18 {
    static String binaryLoop(int n) {
        if (n == 0) return "0";
        String result = "";
        while (n > 0) {
            result = (n % 2) + result;
            n /= 2;
        }
        return result;
    }

    static String binaryRecursive(int n) {
        if (n < 2) return String.valueOf(n);
        return binaryRecursive(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative decimal integer: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
            return;
        }
        System.out.println("Using loop: " + binaryLoop(n));
        System.out.println("Using recursion: " + binaryRecursive(n));
    }
}