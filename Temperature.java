/* the call temperatur.fromFarenheit(104.0) uses the class name and returns
 * a temperature object, so method header is public static temperature
 * fromFarenheit(double fahrenheit). I chose to store celcius  because I can
 * calculate farenheit whenever i need it. If I stored both, calling warm()
 * would hav to update both values or they could disagree
 */



public class Temperature{
	
    private double celsius;

    public Temperature(double celsius) {
		
        this.celsius = celsius;
        
    }

    public static Temperature fromFahrenheit(double fahrenheit) {
		
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        
        return new Temperature(celsius);
    }

    public double getCelsius(){
		
        return celsius;
        
    }

    public double getFahrenheit(){
		
        return celsius * 9.0 / 5.0 + 32;
    }

    public boolean isFreezing() {
        return celsius <= 0;
        
        
    }

    public boolean warmerThan(Temperature other){
		
        return celsius > other.celsius;
        
    }
    public void warm(double amount) {
        celsius += amount;
        
    }

    public boolean equals(Temperature other) {
		
        return other != null && celsius == other.celsius;
    }

    public String toString() {
		
        return celsius + " C";
    }
    
    
}
