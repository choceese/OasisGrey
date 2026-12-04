public class DataCenter {
    private int maxRate;
    private int completionRate;

    public DataCenter(int maxRate) {
        this.maxRate = maxRate;
        this.completionRate = 0;
    }


    public void addCompletion(int amount) {
        completionRate += amount;
        if (completionRate > maxRate) {
            completionRate = maxRate;
        }
        if (completionRate < 0) {
            completionRate = 0;
        }
    }

    public int getCompletionRate() {
        return completionRate;
    }

    public boolean isFull() {
        return completionRate >= maxRate;
    }
}
