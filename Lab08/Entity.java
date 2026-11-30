/**
 * Base class for everything that lives on the board (Pacman, Ghost, Food).
 * Pacman, Ghost and Food INHERIT from this class.
 */
public abstract class Entity {
    protected int row;
    protected int col;

    public Entity(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public boolean isAt(int r, int c) {
        return row == r && col == c;
    }

    /** Each entity decides which character represents it on the board. */
    public abstract char getSymbol();
}