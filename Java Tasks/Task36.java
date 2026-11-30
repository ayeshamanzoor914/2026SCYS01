import java.util.Scanner;
class Task36 {
    static boolean validGroup(int[][] grid, int startRow, int startCol, int rowStep, int colStep) {
        boolean[] seen = new boolean[10];
        for (int i = 0; i < 9; i++) {
            int value = grid[startRow + i * rowStep][startCol + i * colStep];
            if (value == 0) continue; // 0 means an empty cell
            if (value < 1 || value > 9 || seen[value]) return false;
            seen[value] = true;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[9][9];
        System.out.println("Enter 81 Sudoku values (use 0 for empty cells):");
        for (int i = 0; i < 9; i++)
            for (int j = 0; j < 9; j++)
                grid[i][j] = sc.nextInt();

        boolean valid = true;
        for (int i = 0; i < 9; i++) {
            if (!validGroup(grid, i, 0, 0, 1)) valid = false; // row
            if (!validGroup(grid, 0, i, 1, 0)) valid = false; // column
        }

        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {
                boolean[] seen = new boolean[10];
                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {
                        int value = grid[i][j];
                        if (value == 0) continue;
                        if (value < 1 || value > 9 || seen[value]) valid = false;
                        else seen[value] = true;
                    }
                }
            }
        }
        System.out.println(valid ? "Valid Sudoku grid" : "Invalid Sudoku grid");
    }
}