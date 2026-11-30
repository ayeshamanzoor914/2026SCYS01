import java.util.Scanner;
    class Task2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter 1st integers: ");
            int a = sc.nextInt();
            System.out.print("Enter 2nd integers: ");


            int b = sc.nextInt();

            System.out.println("Before swapping: a = " + a + ", b = " + b);
            a = a + b;
            b = a - b;
            a = a - b;
            System.out.println("After swapping: a = " + a + ", b = " + b);
        }
    }

