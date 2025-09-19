import org.code.neighborhood.*;

public class NeighborhoodRunner {
  public static void main(String[] args) {
    
background p = new background();
outline o = new outline();
color k = new color();
   
    /* gives each painter paint
    */
    
    p.setPaint(200);
    o.setPaint(200);
    k.setPaint(200);

    /* paints the outline
    */
    
  if(p.hasPaint()){
    p.paint("LightBlue");
    p.paintLine("LightBlue");
  }
    p.turnRight();
    p.moveFast();
    o.start();

    /* paints the outline
    */
    
  if(o.hasPaint()){
    o.outline("black");
  }

    /*paints the watermelon with color
    */
    
  if(k.hasPaint()){
    k.colorIn();
  }
  }
}