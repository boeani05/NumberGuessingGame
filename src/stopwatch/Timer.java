package stopwatch;

public class Timer {
    private long startingTime;
    private long endingTime;

    public void start() {
        this.startingTime = System.currentTimeMillis();
    }

    public void stop() {
        this.endingTime = System.currentTimeMillis();
    }

    public long timeNeededToGuessNumber() {
        return (endingTime - startingTime) / 1000;
    }
}
