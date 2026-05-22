import java.awt.*;

/**
  This DrawingObject interface represents the object to be drawn in the canvas.
  All classes that implements this interface must provide an implementation for the draw method.
	
  @author Kelvin M. Cai (231181)
	@author Schonn Michael L. Serrano (235771)
	@version 08 March 2024
	
	I have not discussed the Java language code in my program 
	with anyone other than my instructor or the teaching assistants 
	assigned to this course.

	I have not used Java language code obtained from another student, 
	or any other unauthorized source, either modified or unmodified.

	If any Java language code or documentation used in my program 
	was obtained from another source, such as a textbook or website, 
	that has been clearly noted with a proper citation in the comments 
  of my program.
**/
public interface DrawingObject {

  /**
    Draws the object to the Graphic2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
  void draw(Graphics2D g2d);
}