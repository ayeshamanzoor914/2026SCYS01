import java.util.Scanner;
class Task37{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (normally 50): ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Factorial is not defined for negative integers.");
            return;
        }

        // Digits are stored least-significant first.
        int[] digits = new int[1000];
        int size = 1;
        digits[0] = 1;

        for (int multiplier = 2; multiplier <= n; multiplier++) {
            int carry = 0;
            for (int i = 0; i < size; i++) {
                int product = digits[i] * multiplier + carry;
                digits[i] = product % 10;
                carry = product / 10;
            }
            while (carry > 0) {
                digits[size] = carry % 10;
                carry /= 10;
                size++;
            }
        }

        System.out.print(n + "! = ");
        for (int i = size - 1; i >= 0; i--) System.out.print(digits[i]);
        System.out.println();
    }
}
