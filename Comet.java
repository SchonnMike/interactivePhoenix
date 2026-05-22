import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

/**
  This Comet class implements the DrawingObject and MotionObject interface and draws a comet onto a JComponent with animation. 
  This composite shape uses the combination of the Feather and Circle objects.
  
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
public class Comet implements DrawingObject, MotionObject {
	private double xPos, yPos, speed;
	private double width, height, rotationDeg;
	private Color coolBlue, lightBlue;

  /**
    Constructs a Comet object with the given x and y position, speed, width, and height. 
    This constructor also stores the rotationDeg for rotating the comet randomly, and sets the color for the comet trail(coolBlue) and ball(lightBlue).

    @param xPos the x-position of the comet
    @param yPos the y-position of the comet
    @param speed the movement/animation speed of the comet
    @param width the width of the comet
    @param height the height of the comet
  **/
	public Comet(double xPos, double yPos, double speed, double width, double height) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.speed = speed;
		this.width = width;
		this.height = height;

		Random random = new Random();
		this.rotationDeg = random.nextInt(60, 121);
		if (xPos < 400) rotationDeg *= -1; // Flip to Face Right

		coolBlue = new Color(90, 130, 255);
		lightBlue = new Color(200, 200, 255);
	}

  /**
    Draws a comet while rotating it accordingly to the Graphics2D canvas. 
    It uses Feather object for the trail, and Circle object for the ball.

    @param g2d the Graphics2D object representing the canvas
  **/
	public void draw(Graphics2D g2d) {
		Feather trail = new Feather(xPos, yPos, width, height, coolBlue);
		Circle ball = new Circle(xPos, yPos + height - width, width, lightBlue);

		g2d.rotate(Math.toRadians(rotationDeg), xPos + width/2, yPos + height/2);
		trail.draw(g2d);
		ball.draw(g2d);
		g2d.rotate(Math.toRadians(-rotationDeg), xPos + width/2, yPos + height/2);
	}

  /**
    Animates or moves the comet accordingly to a certain speed and direction.
  **/
	public void move() {
		xPos += speed * Math.cos(Math.toRadians(270 - rotationDeg));
		yPos -= speed * Math.sin(Math.toRadians(270 - rotationDeg));
	}
}