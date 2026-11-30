class Task30 {
    static final int N = 6;
    static int solutions = 0;
    static int[] queenColumn = new int[N];
    static int[] firstSolution = null;

    static boolean safe(int row, int col) {
        for (int previousRow = 0; previousRow < row; previousRow++) {
            int previousCol = queenColumn[previousRow];
            if (previousCol == col ||
                    Math.abs(previousCol - col) == Math.abs(previousRow - row))
                return false;
        }
        return true;
    }

    static void solve(int row) {
        if (row == N) {
            solutions++;
            if (firstSolution == null) firstSolution = queenColumn.clone();
            return;
        }
        for (int col = 0; col < N; col++) {
            if (safe(row, col)) {
                queenColumn[row] = col;
                solve(row + 1);
            }
        }
    }

    public static void main(String[] args) {
        solve(0);
        System.out.println("Total solutions for N = 6: " + solutions);
        System.out.println("One valid board (Q = queen, . = empty):");
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++)
                System.out.print(firstSolution[row] == col ? "Q " : ". ");
            System.out.println();
        }
    }
}