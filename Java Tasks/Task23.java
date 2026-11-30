import java.util.Scanner;
class Task23{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Rows must be positive.");
            return;
        }

        int[][] triangle = new int[n][];
        for (int i = 0; i < n; i++) {
            triangle[i] = new int[i + 1];
            triangle[i][0] = 1;
            triangle[i][i] = 1;
            for (int j = 1; j < i; j++)
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < triangle[i].length; j++)
                System.out.print(triangle[i][j] + " ");
            System.out.println();
        }
    }
}