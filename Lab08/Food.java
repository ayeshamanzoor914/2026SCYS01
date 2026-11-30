/**
 * Food: the items Pacman collects.
 */
public class Food extends Entity {
    private static final int POINTS = 10;
    private boolean eaten;

    public Food(int row, int col) {
        super(row, col);
        this.eaten = false;
    }

    public int getPoints() { return POINTS; }
    public boolean isEaten() { return eaten; }
    public void eat() { eaten = true; }

    @Override
    public char getSymbol() { return '.'; }
}