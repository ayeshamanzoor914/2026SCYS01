// DigitalTimer.java
public class DigitalTimer {
    private Counter hours = new Counter(24);
    private Counter minutes = new Counter(60);

    public DigitalTimer() { }  // starts at 00:00

    public DigitalTimer(int h, int m) {
        set(h, m);
    }

    public void set(int h, int m) {
        if (h < 0 || h > 23 || m < 0 || m > 59) {
            System.out.println("Invalid time! Hours 0-23, minutes 0-59.");
            return;
        }
        hours.set(h);
        minutes.set(m);
    }

    public void tick() {
        minutes.increment();
        if (minutes.isZero()) {   // minutes wrapped from 59 to 0
            hours.increment();
        }
    }

    public String toString() {
        return String.format("%02d:%02d", hours.get(), minutes.get());
    }
}