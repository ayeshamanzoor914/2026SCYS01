import java.util.Scanner;
class Task29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Length of first sorted array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter its sorted elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.print("Length of second sorted array: ");
        int m = sc.nextInt();
        int[] b = new int[m];
        System.out.println("Enter its sorted elements:");
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();

        int[] merged = new int[n + m];
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (a[i] <= b[j]) merged[k++] = a[i++];
            else merged[k++] = b[j++];
        }
        while (i < n) merged[k++] = a[i++];
        while (j < m) merged[k++] = b[j++];

        for (int x : merged) System.out.print(x + " ");
        System.out.println();
    }}