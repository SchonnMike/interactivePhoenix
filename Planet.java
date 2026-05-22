import java.awt.*;
import java.awt.geom.*;
import java.util.Random;

/**
    This Planet class implements the DrawingObject interface and draws a planet onto a JComponent with animation. 
    It draws a random planet among the three designs.
	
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
public class Planet implements DrawingObject {
	private int designNum;
	private double xPos, yPos, size, rotateAngle;
	private Color color;

    /**
        Constructs a Planet object with the given x and y position, size, and color. 
        Also sets a random design among the three planets and a random rotation angle.

        @param xPos the x-position of the planet
        @param yPos the y-position of the planet
        @param size the size of the planet
        @param color the color of the planet
    **/
	public Planet(double xPos, double yPos, double size, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.size = size;
		this.color = color;
		
		Random random = new Random();
		designNum = random.nextInt(3);
		rotateAngle = 30 * random.nextInt(-1, 2);
	}

    /**
        Draws the base of the planet and a random design among the three choices: featherLineDesign, circleDesign, and ringDesign. 
        Also rotates the planet in a specific angle.

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
		Circle base = new Circle(xPos, yPos, size, color);
		base.draw(g2d);
		
		g2d.rotate(Math.toRadians(rotateAngle), xPos + size/2, yPos + size/2);
		
		switch (designNum) {
			case 0:
				featherLineDesign(g2d);
				break;
			case 1:
				circleDesign(g2d);
				break;
			case 2:
				ringDesign(g2d);
				break;
		}
		
		g2d.rotate(Math.toRadians(-rotateAngle), xPos + size/2, yPos + size/2);
	}
	
// DESIGN METHODS

    /**
        Draws a combination of feather and line design to the planet with the use of Feather and Line objects. 
        The values are in scale with the base shape of the planet.

        @param g2d the Graphics2D object representing the canvas
    **/
	private void featherLineDesign(Graphics2D g2d) {
		// Feathers
		Double[][] gapPositions = {{0.28, 0.15}, {0.40, 0.25}, {0.48, 0.50}, {0.55, 0.60}, {0.30, 0.90}};
		for (Double[] position : gapPositions) {
			Feather feather = new Feather(xPos + size*position[0], yPos + size*position[1], size*0.01, size*0.40, color.darker().darker());
			g2d.rotate(Math.toRadians(-90), xPos + size*position[0], yPos + size*position[1]);
			feather.draw(g2d);
			g2d.rotate(Math.toRadians(90), xPos + size*position[0], yPos + size*position[1]);
		}
		
		// Lines
		// {xStart, xEnd, yPos}
		double[][] linePositions = {{0.27, 0.47, 0.18}, {0.58, 0.78, 0.28}, {0.20, 0.60, 0.40}, {0.20, 0.43, 0.50},
									{0.60, 0.80, 0.60}, {0.30, 0.50, 0.75}, {0.50, 0.80, 0.80}};

		for (double[] position : linePositions) {
			Line line = new Line(xPos + size*position[0], yPos + size*position[2],
								 xPos + size*position[1], yPos + size*position[2],
								 1.2, color.darker());
			line.draw(g2d);
		}
	}

    /**
        Draws a circle design to the planet with the use of Circle objects. 
        The values are in scale with the base shape of the planet.

        @param g2d the Graphics2D object representing the canvas
    **/

	private void circleDesign(Graphics2D g2d) {
		// x-position, y-position, and size
		Double[][] circleProportions = {{0.25, 0.50, 0.32}, {0.20, 0.20, 0.20}, {0.70, 0.60, 0.18},
		{0.50, 0.15, 0.28}, {0.65, 0.50, 0.04}, {0.50, 0.15, 0.02}, {0.45, 0.35, 0.02}, {0.90, 0.50, 0.02}};
		for (Double[] proportions : circleProportions) {
			Circle circle = new Circle(xPos + size * proportions[0], yPos + size * proportions[1], size * proportions[2], color.darker());
			circle.draw(g2d);
		}
	}

    /**
        Draws a Saturn-like ring design to the planet with the use of curves. 
        The values are in scale with the base shape of the planet.

        @param g2d the Graphics2D object representing the canvas
    **/
	private void ringDesign(Graphics2D g2d) {
		Path2D.Double saturnRing = new Path2D.Double();
		saturnRing.moveTo(xPos, yPos + size * .5);
		saturnRing.curveTo(xPos - size * 1.75, yPos + size * .75, xPos + size * 2.5, yPos + size * .75, xPos + size, yPos + size * .5);
		
		Path2D.Double[] rings = new Path2D.Double[4];
		for (int i = 0; i < rings.length; i++) rings[i] = new Path2D.Double();
		
		rings[0].moveTo(xPos + size * .2, yPos + size * .1);
		rings[0].curveTo(xPos + size * .2, yPos + size * .25, xPos + size, yPos + size * .25, xPos + size * .8, yPos + size * .1);
		rings[1].moveTo(xPos + size * .05, yPos + size * .3);
		rings[1].curveTo(xPos + size * .3, yPos + size * .5, xPos + size, yPos + size * .5, xPos + size * .95, yPos + size * .3);
		rings[2].moveTo(xPos + size * .025, yPos + size * .6);
		rings[2].curveTo(xPos + size * .3, yPos + size * .75, xPos + size, yPos + size * .75, xPos + size * .975, yPos + size * .6);
		rings[3].moveTo(xPos + size * .1, yPos + size * .8);
		rings[3].curveTo(xPos + size * .3, yPos + size * .95, xPos + size * .8, yPos + size * .95, xPos + size * .9, yPos + size * .8);

		g2d.setColor(color.darker().darker());
		g2d.setStroke(new BasicStroke(2));
		for (Path2D.Double ring : rings) g2d.draw(ring);
		
		g2d.setStroke(new BasicStroke(5));
		g2d.setColor(color.darker());
		g2d.draw(saturnRing);
		
		// Resets Stroke
		g2d.setStroke(new BasicStroke());
	}
}