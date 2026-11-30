import java.util.Scanner;
class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        if ((n / 2) * 2 == n)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}
