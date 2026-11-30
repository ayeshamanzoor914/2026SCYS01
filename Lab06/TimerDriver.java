// TimerDriver.java (my own quick test, use your provided one if you have it)
public class TimerDriver {
    public static void main(String[] args) {
        DigitalTimer t = new DigitalTimer();
        System.out.println(t);          // 00:00
        t.set(23, 59);
        t.tick();
        System.out.println(t);          // 00:00 (wrapped)
        t.set(10, 59);
        t.tick();
        System.out.println(t);          // 11:00
        t.set(25, 10);                  // prints invalid message
    }
}