public class ClickCounter {
    private int count;
    private int limit;

    public ClickCounter(int limit) {
        this.limit = limit;
        count = 0;
    }

    public void click() {
        if (count < limit) {
            count++;
        }
    }

    public int getCount() {
        return count;
    }

    public boolean isFull() {
        return count == limit;
    }

    public void reset() {
        count = 0;
    }

    public String toString() {
        return "Count: " + count + "/" + limit;
    }
}
