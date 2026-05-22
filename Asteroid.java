import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

/**
    This Asteroid class implements the DrawingObject and MotionObject interface and draws an asteroid onto a JComponent with animation. 
    This class makes use Circle objects and ellipses.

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
public class Asteroid implements DrawingObject, MotionObject {
	private int designNum;
	private double xPos, yPos, speed;
	private double size, rotationDeg;
	private Color midGray, darkGray;

    /**
        Constructs an Asteroid object with the given x and y position, speed, and size. 
        This constructor also stores a random rotationDeg for rotating the asteroid, and sets the color for the asteroid.

        @param xPos the x-position of the asteroid
        @param yPos the y-position of the asteroid
        @param speed the movement/animation speed of the asteroid
        @param size the size of the asteroid
    **/
	public Asteroid(double xPos, double yPos, double speed, double size) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.speed = speed;
		this.size = size;

		rotationDeg = new Random().nextInt(360);
		midGray = new Color(118, 118, 118);
		darkGray = new Color(147, 146, 140);
	}

    /**
        Draws an asteroid using the Circle objects for the rock and ellipses for holes while rotating it accordingly to the Graphics2D canvas. 

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
		Circle[] rocks = {
			new Circle(xPos, yPos, size, midGray),
			new Circle(xPos + size * .2, yPos - size * .2, size * .8, midGray),
			new Circle(xPos + size * .4, yPos + size * .3, size * .7, midGray)
		};

		Ellipse2D.Double[] holes = {
			new Ellipse2D.Double(xPos + size * .175, yPos + size * .45, size * .35, size * .25),
			new Ellipse2D.Double(xPos + size * .45, yPos - size * .05, size * .35, size * .25),
			new Ellipse2D.Double(xPos + size * .7, yPos + size * .55, size * .3, size * .25)
		};
		
		g2d.rotate(Math.toRadians(rotationDeg), xPos+size/2, yPos+size/2);
		for (Circle rock : rocks) rock.draw(g2d);
		g2d.setColor(darkGray);
		for (Ellipse2D.Double hole : holes) g2d.fill(hole);
		g2d.rotate(Math.toRadians(-rotationDeg), xPos+size/2, yPos+size/2);
	}

    /**
        Animates the rotation of the asteroid to a certain speed.
    **/
	public void move() {
		rotationDeg += speed;
	}
}