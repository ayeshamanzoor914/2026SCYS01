// RandomWalker.java (Hasan)
import java.util.Random;

public class RandomWalker extends Walker {
    private Random rand = new Random();

    public RandomWalker(String name, Obstacles o) { super(name, o); }

    public void walk() {
        int d = rand.nextInt(4);
        if (d == 0) move(0, 1);
        else if (d == 1) move(0, -1);
        else if (d == 2) move(-1, 0);
        else move(1, 0);
    }
}