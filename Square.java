import java.awt.*;
import java.awt.geom.*;

/**
	This Square class implements the DrawingObject interface and draws a basic square onto a JComponent. 
  	It aids in making the balloons.
	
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
public class Square implements DrawingObject {
	private double xPos, yPos, size;
	private Color color;

  /**
    Constructs a Square object with the given x and y position, size, and color.

    @param xPos the x-position of the square
    @param yPos the y-position of the square
    @param size the size (same length and width) of the square
    @param color the color of the square
  **/
	public Square(double xPos, double yPos, double size, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.size = size;
		this.color = color;
	}

  /**
    Draws a square to the Graphics2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Rectangle2D.Double square = new Rectangle2D.Double(xPos, yPos, size, size);
		g2d.setColor(color);
		g2d.fill(square);
	}
}