// DirectedWalker.java (Ali)
public class DirectedWalker extends Walker {
    public DirectedWalker(String name, Obstacles o) { super(name, o); }

    public void walk(char dir) {
        if (dir == '^') move(0, 1);
        else if (dir == 'v') move(0, -1);
        else if (dir == '<') move(-1, 0);
        else if (dir == '>') move(1, 0);
    }
}