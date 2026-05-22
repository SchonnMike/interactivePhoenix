import java.awt.*;
import java.awt.geom.*;

/**
    This Tree class implements the DrawingObject interface and draws a tree onto a JComponent. 
    It uses a rectangle and Triangle objects to create a tree.
	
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
public class Tree implements DrawingObject{
	private double xPos, yPos, width, height;
	private Color color, brown;

    /**
        Constructs a Tree object with the given x and y position, width, height, and color.

        @param xPos the x-position of the tree
        @param yPos the y-position of the tree
        @param width the width of the tree
        @param height the height of the tree
        @param color the color of the tree (specifically its layers of leaves)
    **/
	public Tree(double xPos, double yPos, double width, double height, Color color) {
		this.xPos = xPos;
		this.yPos = yPos;
		this.width = width;
		this.height = height;
		this.color = color;
		brown = new Color(145, 95, 66);
	}

    /**
        Draws a tree to the Graphics2D canvas. Uses an array (of Triangle object) to iterate the layers of leaves of the tree and a rectangle for the trunk.

        @param g2d the Graphics2D object representing the canvas
    **/
	public void draw(Graphics2D g2d) {
		Triangle[] layers = new Triangle[3];
		for (int i = 0; i < 3; i++) {
			Color color = this.color;
			for (int j = 0; j < i; j++) color = color.darker();
			layers[i] = new Triangle(xPos, yPos+height*i/4, width, height/2, color);
		}
		Rectangle2D.Double trunk = new Rectangle2D.Double(xPos+width*0.35, yPos+height*3/4, width/4, height/2);


		g2d.fill(trunk);
		for (int i = layers.length-1; i >= 0; i--) layers[i].draw(g2d);
		g2d.setColor(brown);
	}
}