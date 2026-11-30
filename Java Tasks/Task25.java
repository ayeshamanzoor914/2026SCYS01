import java.util.Scanner;
class Task25 {
    static int binarySearch(int[] a, int target) {
        int left = 0, right = a.length - 1, steps = 0;
        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;
            if (a[mid] == target) {
                System.out.println("Any occurrence found at index " + mid);
                System.out.println("Steps taken = " + steps);
                return mid;
            } else if (a[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Not found. Steps taken = " + steps);
        return -1;
    }

    static int firstOccurrence(int[] a, int target) {
        int left = 0, right = a.length - 1, answer = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (a[mid] >= target) {
                if (a[mid] == target) answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array length: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter sorted array elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Target: ");
        int target = sc.nextInt();

        binarySearch(a, target);
        System.out.println("First occurrence index = " + firstOccurrence(a, target));
    }
}
