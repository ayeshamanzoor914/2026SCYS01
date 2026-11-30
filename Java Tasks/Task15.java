import java.util.Scanner;
class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array length: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            boolean seen = false;
            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    seen = true;
                    break;
                }
            }
            if (!seen) {
                a[uniqueCount] = a[i];
                uniqueCount++;
            }
        }

        for (int i = 0; i < uniqueCount; i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }
}
