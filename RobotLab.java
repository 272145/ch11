public class RobotLab {
    public static void main(String[] args) {
		
        Robot square = new Robot("Square", 0, 0);

        for (int i = 0; i < 4; i++) {
            square.forward(5);
            square.turnRight();
            
            
        }

        System.out.println(square);
        
        System.out.println(square.getDistanceTravelled());
        Robot mover = new Robot("Mover", 1, 1);
        Robot home = new Robot("Home", 0, 0);

        moveTo(mover, -4, 7);
        System.out.println(mover);
        
        moveTo(mover, 0, 0);
        System.out.println("Home: " + mover.sameSpot(home));

        Robot spiral = new Robot("Spiral", 0, 0);
        int moves = 0;


        while (spiral.distanceTo(home) <= 20){
            moves++;
            spiral.forward(moves);
            if (spiral.distanceTo(home) <= 20) {
                spiral.turnRight();
            }
            
        }

        System.out.println(spiral);
        
        System.out.println("Moves: " + moves);
        System.out.println("Distance travelled: " + spiral.getDistanceTravelled());
    }

    public static void face(Robot r, String direction){
		
        while (!r.getHeading().equals(direction)) {
			
            r.turnRight();
        }
    }

    public static void moveTo(Robot r, int targetX, int targetY){
        int dx = targetX - r.getX();
        int dy = targetY - r.getY();

        if (dx > 0) {
            face(r, "E");
            
            r.forward(dx);
            
        } else if (dx < 0) {
			
            face(r, "W");
            r.forward(-dx);
            
        }

        if (dy > 0) {
            face(r, "N");
            
            r.forward(dy);
        } else if (dy < 0) {
			
            face(r, "S");
            r.forward(-dy);
        }
        
    }
    
    
}
