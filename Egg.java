import java.awt.*;
import java.awt.geom.*;

/**
    This Egg class implements the DrawingObject and MotionObject interface and draws an egg onto a JComponent with animation. 
    The egg consists of two inner classes: an UpperShell and a LowerShell.
	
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
public class Egg implements DrawingObject, MotionObject {	
	private double xPos, yPos, speed;
	private double width, height;
	private Color color;
	public UpperShell us;
	public LowerShell ls;

    /**
        Constructs an Egg object with the given x and y position, width, and color. 

        @param xPos the x-position of the egg
        @param yPos the y-position of the egg
        @param speed the speed of the egg's animation
        @param width the width of the egg
        @param color the color of the egg
    **/
	public Egg(double xPos, double yPos, double speed, double width, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.speed = speed;
		this.width = width;
		this.height = width*1.2;
		this.color = color;

		us = new UpperShell();
		ls = new LowerShell();
	}

    /**
        Draws an egg to the Graphics2D canvas and checks if the egg is cracked. 

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
		g2d.setColor(color);
		if (us != null) us.draw(g2d);
		ls.draw(g2d);
	}
	
    /**
        Animates the egg by cracking the egg open.
    **/
	public void move() {
		us = null; // Remove Upper Shell
	}
	
    /**
        Draws a zigzag pattern to the egg, forming a crack that acts as a separator between the upper and lower shells. 

        @param shell a path object representing the shell to which the zigzag pattern will be added 
    **/
	private void addZigzag(Path2D.Double shell) {
		for (int i = 9; i >= 0; i--) {
			if (i%2 == 1) shell.lineTo(xPos + width*i/10, yPos + height*0.65/1.2);
			else shell.lineTo(xPos + width*i/10, yPos + height*0.625);
		}
	}

    /**
        This inner class represents the upper shell of the egg (upper eggshell).
		It defines the appearance of the upper shape of the egg.
    **/
	class UpperShell {
		Path2D.Double shell;

        /**
            Constructs the upper shell by initializing a new path to the shell.
        **/
		public UpperShell() {
			shell = new Path2D.Double();
		}

        /**
            Draws the upper shell of the egg to the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			shell.moveTo(xPos, yPos + height*0.625);
			shell.curveTo(xPos + width*0.1, yPos - height*0.25/1.2,
						xPos + width*0.9, yPos - height*0.25/1.2,
						xPos + width, yPos + height*0.625);
			addZigzag(shell);
			shell.closePath();

			g2d.fill(shell);
        }
	}

    /**
        This inner class represents the lower shell of the egg (lower eggshell).
		It defines the appearance of the lower shape of the egg.
    **/
	class LowerShell {
		Path2D.Double shell = new Path2D.Double();

        /**
            Constructs the lower shell by initializing a new path to the shell.
        **/
		public LowerShell() {
			shell = new Path2D.Double();
		}

        /**
            Draws the lower shell of the egg to the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			shell.moveTo(xPos, yPos + height*0.625);
			shell.curveTo(xPos, yPos + height*1.125,
						xPos + width, yPos + height*1.125,
						xPos + width, yPos + height*0.625);
			addZigzag(shell);
			shell.closePath();

			g2d.fill(shell);
		}
	}
}