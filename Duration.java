public class Duration {
    private int hours;
    private int minutes;
    private int seconds;
    public Duration(int hours, int minutes, int seconds) {
		
        this(hours * 3600 + minutes * 60 + seconds);
        
    }
    
    
   
    public Duration(int totalSeconds) {
        setTime(totalSeconds);
        
    }

    private void setTime(int totalSeconds) {
        hours = Math.floorDiv(totalSeconds, 3600);
        
        minutes = Math.floorMod(totalSeconds, 3600) / 60;
        seconds = Math.floorMod(totalSeconds, 60);
        
        
    }

    public int getHours() {
		
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
        
    }

    public int getTotalSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
        
        
    }

    public Duration add(Duration other) {
		
        return new Duration(getTotalSeconds() + other.getTotalSeconds());
    }

    public void increment(int secs) {
		
        setTime(getTotalSeconds() + secs);
    }

    public boolean equals(Duration other) {
		
        return other != null && getTotalSeconds() == other.getTotalSeconds();
    }

    private static String twoDigits(int n) {
		
        if (n < 10) {
			
            return "0" + n;
        }
        
        return "" + n;
        
    }

    public String toString() {
		
        return hours + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
        
        
    }
    
    
    
}
