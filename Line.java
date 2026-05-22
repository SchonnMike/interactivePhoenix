import java.awt.*;
import java.awt.geom.*;

/**
	This Line class implements the DrawingObject interface and draws a basic line onto a JComponent. 
  	It aids in making the balloons and planets.
	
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
public class Line implements DrawingObject {
	private double xStart, yStart, xEnd, yEnd, thickness;
	private Color color;


  /**
    Constructs a Line object with the given x and y starting and ending position, thickness, and color.

    @param xStart the x value starting point for line segment
    @param yStart the y value starting point for line segment
    @param xEnd the x value ending point for line segment
    @param yEnd the y value ending point for line segment
    @param thickness the thickness of the line
    @param color the color of the line
  **/
	public Line(double xStart, double yStart, double xEnd, double yEnd, double thickness, Color color) {
		this.xStart = xStart;
		this.yStart = yStart;
		this.xEnd = xEnd;
		this.yEnd = yEnd;
		this.thickness = thickness;
		this.color = color;
	}

  /**
    Draws a line to the Graphics2D canvas.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Line2D.Double line = new Line2D.Double(xStart, yStart, xEnd, yEnd);
		g2d.setStroke(new BasicStroke((float) thickness));
		g2d.setColor(color);
		g2d.draw(line);
		g2d.setStroke(new BasicStroke()); // Default line thickness
	}
}