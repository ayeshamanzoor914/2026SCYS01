import java.util.Scanner;
class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < a.length; i++)
            a[i] = sc.nextInt();

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > largest) {
                second = largest;
                largest = x;
            } else if (x < largest && x > second) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE) {
            // Handle the case where MIN_VALUE itself might be the second-largest value.
            boolean found = false;
            for (int x : a)
                if (x < largest) found = true;
            if (!found)
                System.out.println("No second distinct largest value.");
            else
                System.out.println("Second largest = " + second);
        } else {
            System.out.println("Second largest = " + second);
        }
    }
}