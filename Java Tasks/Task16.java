import java.util.Scanner;
class Task16{
    static long multiplications = 0;

    static long power(long x, int n) {
        if (n == 0) return 1;
        long half = power(x, n / 2);
        multiplications++;
        long result = half * half;
        if (n % 2 != 0) {
            multiplications++;
            result *= x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base x: ");
        long x = sc.nextLong();
        int n = 30;
        long result = power(x, n);
        System.out.println(x + "^" + n + " = " + result + " (may overflow long)");
        System.out.println("Multiplications = " + multiplications);
    }
}
