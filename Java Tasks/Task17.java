import java.util.Scanner;
class Task17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];
        System.out.println("Enter 9 matrix values:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Transpose:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                System.out.print(a[j][i] + " ");
            System.out.println();
        }

        boolean symmetric = true;
        for (int i = 0; i < 3; i++)
            for (int j = i + 1; j < 3; j++)
                if (a[i][j] != a[j][i]) symmetric = false;

        System.out.println("Symmetric = " + symmetric);
    }
}