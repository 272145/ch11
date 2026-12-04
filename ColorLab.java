 /* B3b 1. c1 makes both variables refer to same color object, c2 brightens
  * so c1 gets brighter
  * 
  * 2.c1==c3 is false because  they are created as separate objects
  * c1.equals(c3) is true because color is capped at 255 so both have blue 
  * at 255
  * 
  * 3. c4.inverse creates and returns a new color, but never saves it, c4
  * tohex prints mixed color's hex code
  */
 
 
 
 
 public class ColorLab {
	 
    public static void main(String[] args){
		
        for (int i = 0; i <= 5; i++){
			
            int red = 255 - 51 * i;
            int blue = 51 * i;
            
            RGBColor colour = new RGBColor(red, 0, blue);
            System.out.println(colour.toHex() + " " + colour);
        }

        RGBColor c1 = new RGBColor(200, 100, 300);
        RGBColor c2 = c1;
        
        RGBColor c3 = new RGBColor(200, 100, 255);

        System.out.println(c1);
        System.out.println(c1 == c3);
        System.out.println(c1.equals(c3));
        
        c2.brighten(50);
        
        System.out.println(c1);

        RGBColor c4 = c1.mix(c3);
        System.out.println(c4);
        c4.inverse();
        
        System.out.println(c4.toHex());
        System.out.println(c1 == c2);

        RGBColor teal = new RGBColor(14, 91, 102);
        RGBColor amber = new RGBColor(155, 20, 88);
        RGBColor paper = new RGBColor(242, 243, 241);
        System.out.println(darkest(teal, amber, paper));
        
        System.out.println(darkest(paper, amber, teal) == teal);
    }

    public static RGBColor darkest(RGBColor a, RGBColor b, RGBColor c){
		
        RGBColor result = a;

        if (b.brightness() < result.brightness()){
            result = b;
            
        }
        if (c.brightness() < result.brightness()) 
        {
            result = c;
            
        }

        return result;
        
        
    }
}
