package util;

public class Timer {
    private final long start;
    
    public Timer() {
        this.start = System.nanoTime();
    }
    
    public double stopMs() {
        return (System.nanoTime() - start) / 1_000_000.0;
    }
}