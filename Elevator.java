public class Elevator {
    private int topFloor;
    private int currentFloor = 1;
    private int floorsTravelled = 0;

    public Elevator(int topFloor) {
		
        this.topFloor = topFloor;
        
    }

    public int getCurrentFloor() {
        return currentFloor;
        
    }

    public int getFloorsTravelled() {
		
        return floorsTravelled;
        
        
    }

    public boolean goTo(int floor) {
        if (floor < 1 || floor > topFloor || floor == currentFloor) {
            return false;
            
        }

        floorsTravelled += Math.abs(floor - currentFloor);
        
        currentFloor = floor;
        
        return true;
    }

    public String toString() {
		
        return "Floor " + currentFloor + " of " + topFloor;
        
        
    }
    
    
    
}
