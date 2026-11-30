// Main.java
import java.util.Scanner;

public class Walkersmain {
    public static void main(String[] args) {
        Obstacles obs = new Obstacles();
        obs.add(1, 2);   // example hurdles
        obs.add(-1, 1);

        DirectedWalker ali = new DirectedWalker("Ali", obs);
        RandomWalker hasan = new RandomWalker("Hasan", obs);
        Scanner sc = new Scanner(System.in);

        System.out.println("Starting: Ali's Location is = 0 : 0   Hassan's Location is = 0 : 0");
        System.out.println("Hasan has Random Movement, Ali follows order");

        while (true) {
            System.out.print("ALi: Where should i go now (^ v < >, q to quit): ");
            char c = sc.next().charAt(0);
            if (c == 'q') break;

            ali.walk(c);
            hasan.walk();

            ali.printLocation();
            hasan.printLocation();
        }
    }
}