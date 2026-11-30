import java.util.Scanner;
class Task12 {
    static void reverse(int[] a, int left, int right) {
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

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

        System.out.print("Rotate left by k = ");
        int k = sc.nextInt();
        k = ((k % n) + n) % n;

        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
        reverse(a, 0, n - 1);

        for (int x : a) System.out.print(x + " ");
        System.out.println();
    }
}
