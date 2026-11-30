import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * GameBoard / Maze: represents the maze and the game board.
 *
 * COMPOSITION: the board creates and owns its Food objects and Ghosts.
 *              They have no meaning without the board.
 * AGGREGATION: the board holds a reference to the Pacman object that is
 *              created outside (in PacmanGame) and passed in.
 */
public class GameBoard {
    // '#' = wall, '.' = open path (food will be placed here)
    private static final String[] LAYOUT = {
            "#####################",
            "#.........#.........#",
            "#.###.###.#.###.###.#",
            "#...................#",
            "#.###.#.#####.#.###.#",
            "#.....#...#...#.....#",
            "#.###.###.#.###.###.#",
            "#...................#",
            "#####################"
    };

    private final int rows;
    private final int cols;
    private final boolean[][] walls;
    private final List<Food> foods;      // composition
    private final List<Ghost> ghosts;    // composition
    private final Pacman pacman;         // aggregation

    public GameBoard(Pacman pacman, double ghostChaseChance, Random random) {
        this.pacman = pacman;
        this.rows = LAYOUT.length;
        this.cols = LAYOUT[0].length();
        this.walls = new boolean[rows][cols];
        this.foods = new ArrayList<>();
        this.ghosts = new ArrayList<>();

        // Starting positions
        pacman.setPosition(7, 10);
        ghosts.add(new Ghost(1, 1, ghostChaseChance, random));
        ghosts.add(new Ghost(1, 19, ghostChaseChance, random));

        buildMaze();
    }

    /** Reads the layout: marks walls and creates a Food object on every free cell. */
    private void buildMaze() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (LAYOUT[r].charAt(c) == '#') {
                    walls[r][c] = true;
                } else if (!pacman.isAt(r, c) && !isGhostStart(r, c)) {
                    foods.add(new Food(r, c));
                }
            }
        }
    }

    private boolean isGhostStart(int r, int c) {
        for (Ghost g : ghosts) {
            if (g.isAt(r, c)) return true;
        }
        return false;
    }

    public boolean isWall(int r, int c) {
        if (r < 0 || r >= rows || c < 0 || c >= cols) return true;
        return walls[r][c];
    }

    /** Returns the uneaten Food at this cell, or null if none. */
    public Food getFoodAt(int r, int c) {
        for (Food f : foods) {
            if (!f.isEaten() && f.isAt(r, c)) return f;
        }
        return null;
    }

    public int remainingFood() {
        int count = 0;
        for (Food f : foods) {
            if (!f.isEaten()) count++;
        }
        return count;
    }

    public List<Ghost> getGhosts() { return ghosts; }

    /** True if any ghost is on the same cell as Pacman. */
    public boolean isPacmanCaught() {
        for (Ghost g : ghosts) {
            if (g.isAt(pacman.getRow(), pacman.getCol())) return true;
        }
        return false;
    }

    /** Clears the console and draws the board, score and game state. */
    public void display(String state, String message) {
        System.out.print("\033[H\033[2J");   // ANSI: clear screen
        System.out.flush();
        System.out.println("=== PACMAN (CLI) ===");
        System.out.println();

        for (int r = 0; r < rows; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < cols; c++) {
                line.append(symbolAt(r, c)).append(' ');
            }
            System.out.println(line);
        }

        System.out.println();
        System.out.println("Score: " + pacman.getScore() + "    Food left: " + remainingFood());
        System.out.println("State: " + state);
        if (message != null && !message.isEmpty()) {
            System.out.println(message);
        }
    }

    /** Priority: Pacman > Ghost > Wall > Food > empty. */
    private char symbolAt(int r, int c) {
        if (pacman.isAt(r, c)) return pacman.getSymbol();
        for (Ghost g : ghosts) {
            if (g.isAt(r, c)) return g.getSymbol();
        }
        if (walls[r][c]) return '#';
        Food f = getFoodAt(r, c);
        if (f != null) return f.getSymbol();
        return ' ';
    }
}