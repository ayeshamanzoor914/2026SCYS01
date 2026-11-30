import java.util.Random;

/**
 * Ghost / Enemy: moves by itself after every Pacman move.
 * The chaseChance controls difficulty:
 *   higher chance  -> ghost moves toward Pacman more often (harder)
 *   lower chance   -> ghost wanders randomly (easier)
 */
public class Ghost extends Entity {
    private final double chaseChance;
    private final Random random;

    public Ghost(int row, int col, double chaseChance, Random random) {
        super(row, col);
        this.chaseChance = chaseChance;
        this.random = random;
    }

    public void move(GameBoard board, Pacman pacman) {
        // Directions: up, down, left, right
        int[][] dirs = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };

        if (random.nextDouble() < chaseChance) {
            // CHASE: pick the free neighbour closest to Pacman
            int bestDist = Integer.MAX_VALUE;
            int bestR = row, bestC = col;
            for (int[] d : dirs) {
                int r = row + d[0];
                int c = col + d[1];
                if (board.isWall(r, c)) continue;
                int dist = Math.abs(r - pacman.getRow()) + Math.abs(c - pacman.getCol());
                if (dist < bestDist) {
                    bestDist = dist;
                    bestR = r;
                    bestC = c;
                }
            }
            setPosition(bestR, bestC);
        } else {
            // WANDER: pick a random free neighbour
            for (int tries = 0; tries < 10; tries++) {
                int[] d = dirs[random.nextInt(4)];
                int r = row + d[0];
                int c = col + d[1];
                if (!board.isWall(r, c)) {
                    setPosition(r, c);
                    return;
                }
            }
        }
    }

    @Override
    public char getSymbol() { return 'G'; }
}