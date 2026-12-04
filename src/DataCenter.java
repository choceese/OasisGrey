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
    public void progressRate() {
        int rate = getCompletionRate();
        int rateCount = rate / 5;
        int filledRate = (100-rate) / 5;
        String completionBar = "[x]".repeat(rateCount);
        String emptyCompletionBar = "[ ]".repeat(filledRate);
        System.out.println("Current Progress Rate");
        System.out.println(completionBar + emptyCompletionBar + " " + rate + "%");
        System.out.println();
    }
}
