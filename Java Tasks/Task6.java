import java.util.Scanner;
class Task6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
            return;
        }

        while (n >= 10) {
            long temp = n;
            long sum = 0;
            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }
            n = sum;
            System.out.println(n);
        }
        if (n < 10)
            System.out.println("Final single digit = " + n);
    }
}
