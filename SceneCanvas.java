import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;

/**
    This SceneCanvas class extends the JComponent and represents the canvas where the scene is drawn.
    It provides the methods for drawing and animating the drawings.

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
public class SceneCanvas extends JComponent {
	private Random random;
	private int fps;

	private Color white, lightGreen, darkGreen, peach;

	private ArrayList<DrawingObject> drawings;
	private double[][] treeArgsList;
	private Phoenix phoenix;
	
	private double yPosScene, yPosSceneLowest;
	private ActionListener animListener;
	private Action leftAction, rightAction;
	private Timer timer;
	
	/**
        Constructs a SceneCanvas that initializes the drawings, colors, and animation listeners.
    **/
	public SceneCanvas() {
		random = new Random();
		fps = 60;

		// Colors
		white = new Color(239, 239, 232);
		lightGreen = new Color(0, 135, 99);
		darkGreen = new Color(24, 128, 28);
		peach = new Color(245, 231, 186);

		// {xPos, yPos, width, height}
		treeArgsList = new double[][]{{360, 1475, 50, 75}, {280, 1475, 65, 90}, {440, 1475, 65, 90}, {200, 1525, 65, 90},
				{320, 1525, 65, 90}, {410, 1525, 65, 90}, {565, 1510, 65, 90}, {510, 1520, 65, 90}, {250, 1575, 80, 105},
				{470, 1550, 80, 105}, {600, 1555, 80, 105}, {120, 1555, 80, 105}, {40, 1525, 100, 125}, {180, 1625, 100, 125},
				{520, 1600, 100, 125}, {680, 1600, 100, 125}, {360, 1555, 80, 105}, {70, 1590, 110, 160}, {-20, 1650, 130, 180},
				{300, 1610, 85, 110}, {430, 1610, 85, 110}, {460, 1650, 130, 180}, {600, 1640, 130, 180}, {210, 1650, 130, 180}};

		// Drawings
		drawings = new ArrayList<DrawingObject>();
		drawings.add(new Background(yPosScene, 0));
		addStars(200, 400);
		drawings.add(new Planet(50, 50, 300, new Color(random.nextInt(240), random.nextInt(240), random.nextInt(240))));
		drawings.add(new Planet(520, 150, 250, new Color(random.nextInt(240), random.nextInt(240), random.nextInt(240))));
		drawings.add(new Planet(400, 500, 200, new Color(random.nextInt(240), random.nextInt(240), random.nextInt(240))));
		addAsteroids(8, 12);
		addComets(3, 6);
		addClouds(10, 12);
		addBalloons(10, 12);
		drawings.add(new Circle(-200, 1550, 1200, lightGreen));
		for (double[] treeArgs : treeArgsList)
			drawings.add(new Tree(treeArgs[0], treeArgs[1], treeArgs[2], treeArgs[3], darkGreen));
		phoenix = new Phoenix(390, 1725, 7.5, 0.6);
		drawings.add(phoenix);
		drawings.add(new Egg(360, 1690, 5, 80, peach));


		// Listener
		yPosScene = phoenix.getY() - 450;
		yPosSceneLowest = yPosScene;
		animListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ae) {
				if (yPosScene >= 0 && yPosScene <= yPosSceneLowest)
					yPosScene = phoenix.getY() - 450;
				if (yPosScene < 0)
					yPosScene = 0;
				if (yPosScene > yPosSceneLowest)
					yPosScene = yPosSceneLowest;
				repaint();
			}
		};

		// Key Bindings
		leftAction = new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (timer.isRunning()) {
					phoenix.changeRotation(-7.5);
				}
			}
		};
		rightAction = new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (timer.isRunning()) {
					phoenix.changeRotation(7.5);
				}
			}
		};
		getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "left");
		getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "right");
		getActionMap().put("left", leftAction);
		getActionMap().put("right", rightAction);

		timer = new Timer(1000/fps, animListener);
	}

    /**
        Places the drawings to scene canvas.

        @param g the Graphics object to render
    **/
	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		
		// RENDERING
		RenderingHints rh = new RenderingHints(
				RenderingHints.KEY_ANTIALIASING,
				RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setRenderingHints(rh);

		// DRAWING
		g2d.translate(0, -yPosScene);
		for (DrawingObject drawing : drawings) {
			drawing.draw(g2d);
			if (drawing instanceof MotionObject) ((MotionObject) drawing).move();
		}
	}

    /**
        Starts the timer for the animation.
    **/
	public void startAnimation() {
		timer.start();
	}
	
    /**
        Stops the timer for animation.
    **/
	public void stopAnimation() {
		timer.stop();
	}

// METHODS FOR ADDING DRAWINGS CAN BE FOUND BELOW
    /**
        Adds random stars to the scene canvas.

        @param starsMin the minimum number of stars to add
        @param starsMax the maximum number of stars to add
    **/
	private void addStars(int starsMin, int starsMax) {
		starsMax++;

		double xMin = 0, xMax = 800;
		double yMin = 0, yMax = 900;
		double sizeMin = 0.8, sizeMax = 2;

		int stars = random.nextInt(starsMax - starsMin) + starsMin;
		double x, y, size;

		for (int i = 0; i < stars; i++) {
			x = random.nextDouble(xMax - xMin) + xMin;
			y = random.nextDouble(yMax - yMin) + yMin;
			size = random.nextDouble(sizeMax - sizeMin) + sizeMin;

			drawings.add(new Circle(x, y, size, white));
		}
	}

    /**
        Adds random asteroids to the scene canvas.

        @param asteroidMin the minimum number of asteroids to add
        @param asteroidMax the maximum number of asteroids to add
    **/
	private void addAsteroids(int asteroidMin, int asteroidMax) {
		asteroidMax++;
		
		double xMin = 0, xMax = 750;
		double yMin = 0, yMax = 850;
		double speedMin = -1, speedMax = 1;
		double sizeMin = 15, sizeMax = 40;

		int asteroids = random.nextInt(asteroidMax - asteroidMin) + asteroidMin;
		double x, y, speed, size;

		for (int i = 0; i < asteroids; i++) {
			x = random.nextDouble(xMax - xMin) + xMin;
			y = random.nextDouble(yMax - yMin) + yMin;
			speed = random.nextDouble(speedMax - speedMin) + speedMin;
			size = random.nextDouble(sizeMax - sizeMin) + sizeMin;

			drawings.add(new Asteroid(x, y, speed, size));
		}
	}
	
    /**
        Adds random comets to the scene canvas.

        @param cometMin the minimum number of comets to add
        @param cometMax the maximum number of comets to add
    **/
	private void addComets(int cometMin, int cometMax) {
		cometMax++;

		double xMin = -100, xMax = 800;
		double yMin = 0, yMax = 800;
		double speedMin = 0.25, speedMax = 0.5;
		double widthMin = 10, widthMax = 15;
		double heightMin = 100, heightMax = 150;

		int comets = random.nextInt(cometMax - cometMin) + cometMin;
		double x, y, speed, width, height;

		for (int i = 0; i < comets; i++) {
			x = random.nextDouble(xMax - xMin) + xMin;
			y = random.nextDouble(yMax - yMin) + yMin;
			speed = random.nextDouble(speedMax - speedMin) + speedMin;
			width = random.nextDouble(widthMax - widthMin) + widthMin;
			height = random.nextDouble(heightMax - heightMin) + heightMin;

			drawings.add(new Comet(x, y, speed, width, height));
		}
	}

    /**
        Adds random clouds to the scene canvas.

        @param cloudMin the minimum number of clouds to add
        @param cloudMax the maximum number of clouds to add
    **/
	private void addClouds(int cloudMin, int cloudMax) {
		cloudMax++;

		double xMin = -10, xMax = 800;
		double yMin = 900, yMax = 1500;
		double widthMin = 200, widthMax = 400;
		double heightMin = 30, heightMax = 75;

		int clouds = random.nextInt(cloudMax - cloudMin) + cloudMin;
		double x, y, length, width;

		for (int i = 0; i < clouds; i++) {
			x = random.nextDouble(xMax - xMin) + xMin;
			y = random.nextDouble(yMax - yMin) + yMin;
			length = random.nextDouble(widthMax - widthMin) + widthMin;
			width = random.nextDouble(heightMax - heightMin) + heightMin;

			drawings.add(new Cloud(x, y, length, width, white));
		}
	}

    /**
        Adds random balloons to the scene canvas.

        @param minBalloons the minimum number of balloons to add
        @param maxBalloons the maximum number of balloons to add
    **/
	private void addBalloons(int minBalloons, int maxBalloons) {
		maxBalloons++;

		double xMin = 0, xMax = 800;
		double yMin = 1000, yMax = 1400;
		double speedMin = 0.1, speedMax = 0.25; 
		double sizeMin = 15, sizeMax = 90;

		int balloons = random.nextInt(maxBalloons - minBalloons) + minBalloons;
		double x, y, speed, size;
		int red, green, blue;

		for (int i = 0; i < balloons; i++) {
			x = random.nextDouble(xMax - xMin) + xMin;
			y = random.nextDouble(yMax - yMin) + yMin;
			speed = random.nextDouble(speedMax - speedMin) + speedMin;
			size = random.nextDouble(sizeMax - sizeMin) + sizeMin;

			drawings.add(new Balloon(x, y, speed, size, new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256))));
		}
	}
}