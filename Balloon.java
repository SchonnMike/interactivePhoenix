import java.awt.*;
import java.awt.geom.*;

/**
	This Balloon class implements the DrawingObject and MotionObject interface and draws a hot air balloon onto a JComponent with animation. 
	This composite shape uses the combination of the Line, Square, and Circle objects.
	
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
public class Balloon implements DrawingObject, MotionObject {
	private double xPos, yPos, speed;
	private double width, height, ropeThickness;
	private Color color, lightBrown, brown;

  /**
    Constructs a Balloon object with the given x and y position, speed, width, and color. 
    This constructor also sets the height and ropeThickness.

    @param xPos the x-position of the balloon
    @param yPos the y-position of the balloon
    @param speed the movement/animation speed of the balloon
    @param width the width of the balloon
    @param color the color of the balloon
  **/
	public Balloon(double xPos, double yPos, double speed, double width, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.speed = speed;
		
		this.width = width;
		this.height = width * 1.5;
		this.color = color;

		ropeThickness = 2;
		lightBrown = new Color(185, 125, 85);
		brown = new Color(145, 95, 66);
	}

  /**
    Draws a hot air balloon to the Graphics2D canvas. 
    It uses the Line object for the ropes, Square object for the basket, and Circle object for the balloon.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Line[] ropes = {
			new Line(xPos + ropeThickness, yPos + height / 3, xPos + width / 2, yPos + height - ropeThickness, ropeThickness, lightBrown),
			new Line(xPos + width / 2, yPos + ropeThickness, xPos + width / 2, yPos + height - ropeThickness, ropeThickness, lightBrown),
			new Line(xPos + width - ropeThickness, yPos + height / 3, xPos + width / 2, yPos + height - ropeThickness, ropeThickness, lightBrown)
		};
		Square basket = new Square(xPos + width * 0.375, yPos + height * 5 / 6, width / 4, brown);
		Circle balloon = new Circle(xPos, yPos, width, color);

		for (Line rope : ropes) rope.draw(g2d);
		basket.draw(g2d);
		balloon.draw(g2d);
	}

  /**
    Animates or moves the balloon to the right in a specific speed.
  **/
	public void move() {
		xPos += speed;
	}
}