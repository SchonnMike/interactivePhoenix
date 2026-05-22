import java.awt.*;
import java.awt.geom.*;

/**
	This Feather class implements the DrawingObject interface and draws a basic feather onto a JComponent. 
  	This basic shape, utilizing basic curves, will be of great use in making the Comet, Planet, and Phoenix class.
	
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
public class Feather implements DrawingObject {
	private double xPos, yPos, width, height;
	private Color color;

  /**
    Constructs a Feather object with the given x and y position, width, height, and color.

    @param xPos the x-position of the feather
    @param yPos the y-position of the feather
    @param width the width of the feather
    @param height the height of the feather
    @param color the color of the feather
  **/
	public Feather(double xPos, double yPos, double width, double height, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.width = width;
		this.height = height;
		this.color = color;
	}

  /**
    Draws a feather by using curves to the Graphics2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Path2D.Double feather = new Path2D.Double();

		feather.moveTo(xPos + width * 0.5, yPos + height);

		feather.curveTo(xPos + width * 0.75, yPos + height,
						xPos + width, yPos + height * 0.9,
						xPos + width, yPos + height * 0.8);

		feather.curveTo(xPos + width, yPos + height * 0.6,
						xPos + width, yPos + height * 0.2,
						xPos + width * 0.5, yPos);

		feather.curveTo(xPos, yPos + height * 0.2,
						xPos, yPos + height * 0.6,
						xPos, yPos + height * 0.8);

		feather.curveTo(xPos, yPos + height * 0.9,
						xPos + width * 0.25, yPos + height,
						xPos + width * 0.5, yPos + height);

		g2d.setColor(color);
		g2d.fill(feather);
	}
}