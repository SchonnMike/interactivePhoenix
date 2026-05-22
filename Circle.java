import java.awt.*;
import java.awt.geom.*;

/**
	This Circle class implements the DrawingObject interface and draws a basic circle shape onto a JComponent. 
  It aids in making the balloons, comets, planets, asteroids, and stars.
	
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
public class Circle implements DrawingObject {
  private double xPos, yPos, size;
  private Color color;

  /**
    Constructs a Circle object with the given x and y position, size, and color.

    @param xPos the x-position of the circle
    @param yPos the y-position of the circle
    @param size the size (same length and width) of the circle
    @param color the color of the circle
  **/
  public Circle(double xPos, double yPos, double size, Color color) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.size = size;
    this.color = color;
  }
	
  /**
    Draws a circle to the Graphics2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
  public void draw(Graphics2D g2d) {
    Ellipse2D.Double circle = new Ellipse2D.Double(xPos, yPos, size, size);
    g2d.setColor(color);
    g2d.fill(circle);
  }
}