/* the line Count: 3/3 after four clicks shows that
 * the color counter stops at it's limit. the last line shows gym at 1/40
 * and door at 0/3 at same time, so each counter has separte count.
 * a static count owuld be shared by both
 */





public class ClickCounter{
    private int count;
    private int limit;

    public ClickCounter(int limit){
		
        this.limit = limit;
        count = 0;
        
    }

    public void click(){
        if (count < limit){
			
            count++;
            
        }
        
        
    }

    public int getCount() {
		
        return count;
    }

    public boolean isFull(){
        return count == limit;
        
        
    }

    public void reset() {
		
        count = 0;
        
    }

    public String toString() {
		
        return "Count: " + count + "/" + limit;
        
    }
    
    
    
}
