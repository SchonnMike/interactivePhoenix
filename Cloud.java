import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

/**
  This Cloud class implements the DrawingObject interface and draws a cloud onto a JComponent. 
  The cloud is formed by the use of ellipses, as well as rotation and random .
	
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
public class Cloud implements DrawingObject {
	private double xPos, yPos;
	private double width, height;
	private Color color;
	private int flipped;

  /**
    Constructs a Cloud object with the given x and y position, width, height, and color.

    @param xPos the x-position of the cloud
    @param yPos the y-position of the cloud
    @param width the width of the cloud
    @param height the height of the cloud
    @param color the color of the cloud
  **/
	public Cloud(double xPos, double yPos, double width, double height, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.width = width;
		this.height = height;
		this.color = color;

		flipped = new Random().nextInt(2);
	}

  /**
    Draws parts of the cloud using ellipses to construct the entirety of a cloud to the Graphics2D canvas.
    Also randomly flips the cloud.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		g2d.setColor(color);

		Ellipse2D.Double[] cloudParts = {
			new Ellipse2D.Double(xPos, yPos + height / 2, width / 3, height / 2),
			new Ellipse2D.Double(xPos + width / 4, yPos, width * 2 / 3, height),
			new Ellipse2D.Double(xPos + width / 12, yPos + height / 2, width * 2 / 3, height / 2),
			new Ellipse2D.Double(xPos + width * 2 / 3, yPos + height / 2, width / 3, height / 2)
		};

		if (flipped == 1) {
			AffineTransform reset = g2d.getTransform();
			g2d.translate(xPos*2, 0);
			g2d.scale(-1, 1);
			for (Ellipse2D.Double part : cloudParts) g2d.fill(part);
			g2d.setTransform(reset);
		} else {
			for (Ellipse2D.Double part : cloudParts) g2d.fill(part);
		}
	}
}