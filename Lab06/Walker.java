// Walker.java
public class Walker {
    protected String name;
    protected int x = 0, y = 0;
    protected Obstacles obstacles;   // association

    public Walker(String name, Obstacles obstacles) {
        this.name = name;
        this.obstacles = obstacles;
    }

    protected void move(int dx, int dy) {
        int nx = x + dx, ny = y + dy;
        if (obstacles.isBlocked(nx, ny)) {
            System.out.println(name + " encounters hurdle at [" + nx + ":" + ny + "]");
        } else {
            x = nx;
            y = ny;
        }
    }

    public void printLocation() {
        System.out.println(name + " is at = " + x + " : " + y);
    }
}