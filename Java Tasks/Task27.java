import java.util.Scanner;
class Task27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Rows and columns: ");
        int n = sc.nextInt(), m = sc.nextInt();
        if (n <= 0 || m <= 0) {
            System.out.println("Rows and columns must be positive.");
            return;
        }

        int[][] a = new int[n][m];
        System.out.println("Enter matrix values:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                a[i][j] = sc.nextInt();

        int top = 0, bottom = n - 1, left = 0, right = m - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) System.out.print(a[top][j] + " ");
            top++;
            for (int i = top; i <= bottom; i++) System.out.print(a[i][right] + " ");
            right--;

            if (top <= bottom) {
                for (int j = right; j >= left; j--) System.out.print(a[bottom][j] + " ");
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) System.out.print(a[i][left] + " ");
                left++;
            }
        }
        System.out.println();
    }
}
