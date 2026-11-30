// Counter.java
public class Counter {
    private int value;
    private int max; // counter wraps back to 0 after max - 1

    public Counter(int max) {
        this.max = max;
        this.value = 0;
    }

    public void increment() { value = (value + 1) % max; }
    public void set(int v)  { value = v; }
    public int get()        { return value; }
    public boolean isZero() { return value == 0; }
}
