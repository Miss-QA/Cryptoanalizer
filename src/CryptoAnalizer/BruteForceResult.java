package CryptoAnalizer;

public class BruteForceResult {
    private final int suggestedKey;
    private final int maxPoints;

    public BruteForceResult(int suggestedKey, int maxPoints) {
        this.suggestedKey = suggestedKey;
        this.maxPoints = maxPoints;
    }

    public int getSuggestedKey() {
        return suggestedKey;
    }

    public int getMaxPoints() {
        return maxPoints;
    }
}