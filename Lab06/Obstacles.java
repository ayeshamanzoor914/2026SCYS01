// Obstacles.java
import java.util.ArrayList;

public class Obstacles {
    private ArrayList<int[]> list = new ArrayList<>();

    public void add(int x, int y) { list.add(new int[]{x, y}); }

    public boolean isBlocked(int x, int y) {
        for (int[] o : list)
            if (o[0] == x && o[1] == y) return true;
        return false;
    }
}