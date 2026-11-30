/**
 * Pacman: the player character.
 * Uses the GameBoard (passed as a parameter) to check walls and eat food.
 */
public class Pacman extends Entity {
    private int score;

    public Pacman(int row, int col) {
        super(row, col);
        this.score = 0;
    }

    public int getScore() { return score; }

    /**
     * Tries to move in the direction given by a command (W/A/S/D).
     * Returns true if Pacman actually moved, false if a wall blocked him.
     */
    public boolean move(char command, GameBoard board) {
        int newRow = row;
        int newCol = col;

        switch (command) {
            case 'U': newRow--; break;
            case 'D': newRow++; break;
            case 'L': newCol--; break;
            case 'R': newCol++; break;
            default: return false;
        }

        if (board.isWall(newRow, newCol)) {
            return false;            // blocked by wall
        }

        setPosition(newRow, newCol);
        eatFoodIfPresent(board);
        return true;
    }

    private void eatFoodIfPresent(GameBoard board) {
        Food food = board.getFoodAt(row, col);
        if (food != null) {
            food.eat();
            score += food.getPoints();
        }
    }

    @Override
    public char getSymbol() { return 'P'; }
}