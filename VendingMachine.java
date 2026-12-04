/* purchase() return -1 three time, when the chips have only
 * 100 of the required 150 cents, when the chips are sold out
 * and when the juice ha only 200 of the required 225 cents. 
 * chips.insert(200) returns false because the machine is osld out
 * so it rejects the money and it's credit stays at 0c. The final
 * output of 3 combines two chip sales and one juice sale, showing
 * that totalSold is static and shared by both machines
 */


public class VendingMachine{
    private String name;
    private int stock;
    private int price;
    
    private int credit;
    private static int totalSold = 0;
    
    public VendingMachine(String name, int stock, int price){
		
        this.name = name;
        this.stock = stock;
        
        this.price = price;
        credit = 0;
        
    }

    public boolean isSoldOut(){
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

    public int purchase(){
		
        if (isSoldOut() || credit < price) {
            return -1;
            
        }

        int change = credit -price;
        
        credit = 0;
        
        stock--;
        totalSold++;
        return change;
        
    }

    public int cancel(){
		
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
