import java.util.Scanner;
class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long n = sc.nextLong();

        if (n < 0) {
            System.out.print("-");
            n = -n;
        }
        if (n == 0) {
            System.out.println(0);
        } else {
            while (n > 0) {
                System.out.print(n % 10);
                n /= 10;
            }
            System.out.println();
        }
    }
}

