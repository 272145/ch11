public class VendingMachine {
    private String name;
    private int stock;
    private int price;
    private int credit;
    private static int totalSold = 0;

    public VendingMachine(String name, int stock, int price) {
        this.name = name;
        this.stock = stock;
        this.price = price;
        credit = 0;
    }

    public boolean isSoldOut() {
        return stock == 0;
    }

    public boolean insert(int cents) {
        if (isSoldOut() || cents <= 0) {
            return false;
        }

        credit += cents;
        return true;
    }

    public int getCredit() {
        return credit;
    }

    public int purchase() {
        if (isSoldOut() || credit < price) {
            return -1;
        }

        int change = credit - price;
        credit = 0;
        stock--;
        totalSold++;
        return change;
    }

    public int cancel() {
        int refund = credit;
        credit = 0;
        return refund;
    }

    public static int getTotalSold() {
        return totalSold;
    }

    public String toString() {
        return name + ": " + stock + " left @ " + price
                + "c, credit " + credit + "c";
    }
}
