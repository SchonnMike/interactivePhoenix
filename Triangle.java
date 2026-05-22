import java.awt.*;
import java.awt.geom.*;

/**
	This Triangle class implements the DrawingObject interface and draws a basic triangle onto a JComponent. 
  	This basic shape will be of great use in making the Tree class.
	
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
public class Triangle implements DrawingObject {
	private double xPos, yPos, base, height;
	private Color color;

  /**
    Constructs a Triangle object with the given x and y position, base, height, and color.

    @param xPos the x-position of the square
    @param yPos the y-position of the square
    @param base the base of the triangle
    @param height the height of the triangle
    @param color the color of the triangle
  **/
	public Triangle(double xPos, double yPos, double base, double height, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.base = base;
		this.height = height;
		this.color = color;
	}

  /**
    Draws a triangle by using three points/paths to the Graphics2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Path2D.Double triangle = new Path2D.Double();
		triangle.moveTo(xPos, yPos + height);
		triangle.lineTo(xPos + base, yPos + height);
		triangle.lineTo(xPos + base / 2, yPos);
		triangle.closePath();

		g2d.setColor(color);
		g2d.fill(triangle);
	}
}