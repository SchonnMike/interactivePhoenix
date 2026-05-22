import java.awt.*;
import java.awt.geom.*;

/**
    This Background class implements the DrawingObject interface and sets/draws the background onto a JComponent. 
    The background makes use of gradient, transitioning from sky to space.
	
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
public class Background implements DrawingObject {
	private double xPos, yPos, width, height;
	private Color skyBlue, midnightPurple;

    /**
        Constructs the background with the given x and y position. The width, height, and colors are fixed at a specific value.

        @param xPos the x-position of the background
        @param yPos the y-position of the background
    **/
	public Background(double xPos, double yPos) {
		this.xPos = xPos;
		this.yPos = yPos;
		
		width = 800;
		height = 1800;
		skyBlue = new Color(135, 206, 235);
		midnightPurple = new Color(29, 17, 53);
	}
	
    /**
        Gets the y-position of the background. 

        @return y-position of the background
    **/
	public double getYPos() {
		return yPos;
	}

    /**
        Draws the background to the Graphics2D canvas. The bottom-most area constituing 1/3 of the whole background is skyBlue; the middle portion also 1/3 of the whole background is a gradient that transitions the sky blue to space or midnightPurple, which constitutes another 1/3.

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
	Rectangle2D.Double bg = new Rectangle2D.Double(0, 0, width, height);	
	GradientPaint gp = new GradientPaint(0, (float) height/3, midnightPurple, 0, (float) height*2/3, skyBlue);

	g2d.setPaint(gp);
	g2d.fill(bg);
	}
}