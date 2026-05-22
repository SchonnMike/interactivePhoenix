import java.awt.*;
import java.awt.geom.*;
import java.util.ArrayList;

/**
    This Phoenix class implements the DrawingObject and MotionObject interface and draws a pheonix onto a JComponent with a flying animation. 
    The phoenix is separated into different inner classes.
	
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
public class Phoenix implements DrawingObject, MotionObject {
	// Coordinates Refer to Head Position
	private double xPos, yPos, speed;
	private double scaleFactor, sizeUnit;
	private double width, height, rotationDeg;
	
	private Color darkOrange, midDarkOrange, midOrange;

	private Head head;
	private Body body;
	private Tail tail;
	private Wing wing;

    /**
        Constructs the Phoenix object with the given x and y position, speed, and scaleFactor. 
        Also initializes the colors, width and height according to scale, rotation, and the four parts of the bird (head, body, tail, and wing).

        @param xPos the x-position of the phoenix
        @param yPos the y-position of the phoenix
        @param speed the movement speed of the phoenix
        @param scaleFactor the scale of the phoenix's size
    **/
	public Phoenix(double xPos, double yPos, double speed, double scaleFactor) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.speed = speed;
		
		this.scaleFactor = scaleFactor;
		this.sizeUnit = 30*scaleFactor;
		
		width = sizeUnit;
		height = sizeUnit*2.5; // Approximation
		rotationDeg = 0;
		
		darkOrange = new Color(172, 97, 21);
		midDarkOrange = new Color(200, 115, 36);
		midOrange = new Color(220, 140, 40);
		
		head = new Head();
		body = new Body();
		tail = new Tail();
		wing = new Wing();
	}
	
    /**
        Draws the entirety of the phoenix to the Graphics2D canvas. 

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
		AffineTransform reset = g2d.getTransform();
		
		g2d.rotate(Math.toRadians(rotationDeg), xPos+width/2, yPos+height/2);
		tail.draw(g2d);
		body.draw(g2d);

		wing.draw(g2d);
		g2d.translate(xPos*2 + sizeUnit, 0);
		g2d.scale(-1, 1);
		wing.draw(g2d);
		g2d.translate(xPos*2 + sizeUnit, 0);
		g2d.scale(-1, 1);

		head.draw(g2d);
		g2d.rotate(Math.toRadians(-rotationDeg), xPos+width/2, yPos+height/2);
	}
	
    /**
        This method scales up or grows the phoenix.

        @param increment the value for increasing the size of phoenix
    **/
	private void grow(double increment) {
		if (scaleFactor < 1.25) {
			scaleFactor += increment;
			
			// Update Values
			sizeUnit = 30*scaleFactor;
			xPos -= sizeUnit*increment/2;
			width = sizeUnit;
			height = sizeUnit*2.5;
		}
	}
		
    /**
        Animates or moves the phoenix and its wings.
    **/
	public void move() {
		grow(0.01);
		wing.flap();
		xPos += speed * Math.cos(Math.toRadians(90 - rotationDeg));
		yPos -= speed * Math.sin(Math.toRadians(90 - rotationDeg));
	}
	
    /**
        Gets the y-position of the phoenix.

        @return y-position of the phoenix
    **/
	public double getY() {
		return yPos;
	}

    /**
        This method rotates the phoenix in a certain degree angle.

        @param degrees the angle to rotate the bird in degrees
    **/
	public void changeRotation(double degrees) {
		rotationDeg += degrees;
	}

// ALL INNER CLASSES CAN BE FOUND BELOW
    /**
        This inner class represents the head of the phoenix.
		It includes the feathers, face, and beak.
    **/
	class Head {
		private double xHead, yHead, headWidth, headHeight;
		private double beakWidth, beakHeight;
		private int numOfFeathers;

        /**
            Constructs the head with the values.
        **/
		public Head() {
			updateValues();
			numOfFeathers = 6;
		}
		
        /**
            Updates the value of head according to scale.
        **/
		private void updateValues() {
			headWidth = sizeUnit*0.8;
			headHeight = sizeUnit*0.9;
			xHead = xPos + (sizeUnit - headWidth) / 2;
			yHead = yPos;
			beakWidth = headWidth/5;
			beakHeight = headWidth/3;
		}
		
        /**
            Draws the feathers of the phoenix using Feather object.

            @param g2d the Graphics2D object representing the canvas
        **/
		private void drawBackFeathers(Graphics2D g2d) {
			AffineTransform reset = g2d.getTransform();

			Feather backFeather = new Feather(xHead + headWidth*2/5, yHead + headHeight, headWidth/5, headHeight/3, midDarkOrange);
			g2d.rotate(Math.PI, xHead + headWidth/2, yHead + headHeight*5/4);
			g2d.rotate(Math.toRadians(-90), xHead + headWidth/2, yHead + headHeight*3/2);

			for (int i = 0; i < numOfFeathers; i++) {
				g2d.rotate(Math.toRadians(180/(numOfFeathers+1)), xHead + headWidth/2, yHead + headHeight*3/2);
				backFeather.draw(g2d);
			}

			g2d.setTransform(reset);
		}

        /**
            Draws the face of the phoenix using ellipses.

            @param g2d the Graphics2D object representing the canvas
        **/
		private void drawFace(Graphics2D g2d) {
			Ellipse2D.Double head = new Ellipse2D.Double(xHead, yHead+beakHeight*2/3, headWidth, headHeight);
			g2d.setColor(midOrange);
			g2d.fill(head);

			Ellipse2D.Double eye = new Ellipse2D.Double(xHead + headWidth*2/9, yHead + beakHeight*1.25, headWidth/9, headHeight/3);
			g2d.setColor(Color.BLACK);
			g2d.fill(eye);
			g2d.translate(headWidth*4/9, 0);
			g2d.fill(eye);
			g2d.translate(-headWidth*4/9, 0);
		}

        /**
            Draws the beak of the phoenix using paths.

            @param g2d the Graphics2D object representing the canvas
        **/
		private void drawBeak(Graphics2D g2d) {
			Path2D.Double beak = new Path2D.Double();
			beak.moveTo(xHead + headWidth/2, yPos);
			beak.lineTo(xHead + headWidth/2 - beakWidth/2, yPos + beakHeight*2/3);
			beak.lineTo(xHead + headWidth/2, yPos + beakHeight);
			beak.lineTo(xHead + headWidth/2 + beakWidth/2, yPos + beakHeight*2/3);
			beak.closePath();
			g2d.setColor(Color.ORANGE);
			g2d.fill(beak);
		}

        /**
            Draws the head of the phoenix on the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			updateValues();
			drawBackFeathers(g2d);
			drawFace(g2d);
			drawBeak(g2d);
		}
	}

    /**
        This inner class represents the body of the phoenix.
		The body is drawn as an upside-down feather.
    **/
	class Body {
		private double xBody, yBody, bodyWidth, bodyHeight;

        /**
            Calls updateValues() update the values for phoenix's body.
        **/
		public Body() {
			updateValues();
		}
		
        /**
            Updates the value of body according to scale.
        **/
		private void updateValues() {
			bodyWidth = sizeUnit*0.75;
			bodyHeight = sizeUnit*1.9;
			xBody = xPos + (sizeUnit - bodyWidth)/2;
			yBody = yPos + sizeUnit/3;
		}
		
        /**
            Draws the body of the phoenix on the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			updateValues();
			Feather body = new Feather(xBody, yBody, bodyWidth, bodyHeight, midOrange);
			g2d.rotate(Math.PI, xBody + bodyWidth/2, yBody + bodyHeight/2);
			body.draw(g2d);
			g2d.rotate(Math.PI, xBody + bodyWidth/2, yBody + bodyHeight/2);
		}
	}

    /**
        This inner class represents the tail of the phoenix.
		It includes the tail structure of the phoenix with the feathers arranged accordingly.
    **/
	class Tail {
		private int numOfFeathers;
		private double xTail, yTail, tailWidth, tailHeight, featherWidth;

        /**
            Constructs the tail with the values.
        **/
		public Tail() {
			updateValues();
			numOfFeathers = 10;
		}
		
        /**
            Updates the value of tail according to scale.
        **/
		private void updateValues() {
			tailWidth = sizeUnit*1.1;
			tailHeight = sizeUnit*0.8;
			xTail = xPos + (sizeUnit - tailWidth)/2;
			yTail = yPos + sizeUnit + tailHeight;
			featherWidth = tailWidth/numOfFeathers;
		}

        /**
            Draws the tail of the phoenix using the Feather object according to scale on the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			updateValues();
			AffineTransform reset = g2d.getTransform();

			Feather tailFeather = new Feather(xTail + (tailWidth - featherWidth)/2, yTail, featherWidth, tailHeight, midDarkOrange);

			double angle = numOfFeathers*2.5;
			g2d.rotate(Math.toRadians(angle), xTail + tailWidth/2, yTail);
			for (int i = 0; i < numOfFeathers; i++) {
				tailFeather.draw(g2d);
				g2d.rotate(Math.toRadians(-angle*2 / numOfFeathers), xTail + tailWidth/2, yTail);
			}

			g2d.setTransform(reset);
		}
	}

    /**
        This inner class represents the wings of the phoenix.
		It also includes methods to animate and draw the feathers for its wings.
    **/
	class Wing {
		private double xWing, yWing, flapVelocity;
		private double minWingAngle, maxWingAngle, currentWingAngle;
		private int[] numsOfFeathers;
		private double[] featherYScales, featherHeightScales, featherAngles;
		private Color[] featherColors;

        /**
            Constructs the wings with the values.
        **/
		public Wing() {
			updatePositions();
			flapVelocity = 10; // Must be positive
			
			minWingAngle = -10;
			maxWingAngle = 20;
			currentWingAngle = maxWingAngle;

			// Order: Bottom, Middle, Top
			numsOfFeathers = new int[] {14, 11, 10};
			featherYScales = new double[] {1, 0.85, 0.8};
			featherHeightScales = new double[] {0.75, 0.5, 0.25};
			featherAngles = new double[] {6.5, 7.5, 8};
			featherColors = new Color[] {Color.ORANGE, midDarkOrange, darkOrange};
		}
		
        /**
            Updates the value of wings according to the x and y positions.
        **/
		private void updatePositions() {
			xWing = xPos;
			yWing = yPos;			
		}

        /**
            Draws the layers of feather to the wing of phoenix.

            @param g2d the Graphics2D object representing the canvas
            @param numOfFeathers the number of feathers in the layer
            @param yScale the scale of y for the position of the feathers
            @param heightScale the scale for height of feathers
            @param angleFeather the angle of the feathers
            @param color the color of the feathers
        **/
		private void drawLayer(Graphics2D g2d, int numOfFeathers, double yScale, double heightScale, double angleFeather, Color color) {
			AffineTransform reset = g2d.getTransform();

			Feather feather;
			double widthFeather = sizeUnit*0.125;
			double heightFeather = sizeUnit*heightScale;
			double xFeather = xWing + 2*widthFeather;
			double yFeather = yWing + sizeUnit*yScale;

			for (int i = 0; i < numOfFeathers; i++) {
				feather = new Feather(xFeather, yFeather, widthFeather, heightFeather, color);
				feather.draw(g2d);
				g2d.rotate(Math.toRadians(angleFeather*(1+i/100)), xFeather, yFeather);

				xFeather -= widthFeather*0.6;
			}
			g2d.setTransform(reset);
		}

        /**
            Draws the wings of phoenix on the Graphics2D canvas.

            @param g2d the Graphics2D object representing the canvas
        **/
		public void draw(Graphics2D g2d) {
			updatePositions();
			g2d.rotate(Math.toRadians(-currentWingAngle), xPos + sizeUnit/2, yWing + sizeUnit*1.5);
			Feather feather;
			for (int i = 0; i < 3; i++) drawLayer(g2d, numsOfFeathers[i], featherYScales[i], featherHeightScales[i], featherAngles[i], featherColors[i]);
			g2d.rotate(Math.toRadians(currentWingAngle), xPos + sizeUnit/2, yWing + sizeUnit*1.5);
		}
		
        /**
            Animates the wings of the phoenix to flap.
        **/
		public void flap() {
			if (currentWingAngle <= minWingAngle || currentWingAngle >= maxWingAngle) flapVelocity *= -1;
			currentWingAngle += flapVelocity;
		}
	}	
}