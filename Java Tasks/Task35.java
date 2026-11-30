import java.util.Scanner;
class Task35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array length: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array must not be empty.");
            return;
        }

        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        long currentSum = a[0], maxSum = a[0];
        int currentStart = 0, bestStart = 0, bestEnd = 0;
        for (int i = 1; i < n; i++) {
            if (a[i] > currentSum + a[i]) {
                currentSum = a[i];
                currentStart = i;
            } else {
                currentSum += a[i];
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = currentStart;
                bestEnd = i;
            }
        }

        System.out.println("Maximum sum = " + maxSum);
        System.out.println("Start index = " + bestStart);
        System.out.println("End index = " + bestEnd);
    }
}