// Tracks how much time has passed since the game started.
public class StopWatch {
	private long startTime;

	public void start() {
		startTime = System.currentTimeMillis();
	}

	private double getElapsedSeconds() {
		long currentTime = System.currentTimeMillis();
		return (currentTime - startTime) / 1000.0;
	}

	public boolean hasTimePassed(double seconds) {
		return getElapsedSeconds() >= seconds;
	}
}
