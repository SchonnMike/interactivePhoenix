import javax.swing.*;
import java.awt.*;
import java.io.*;
import javax.sound.sampled.*;
import java.awt.event.*;

/**
    This SceneFrame class represents the main frame.
    It contains JFrame and setUpGUI for animations.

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
public class SceneFrame {
	private JFrame frame;
	private SceneCanvas sc;
	private Clip clip;
	
	private JButton startButton;
	private ActionListener buttonListener;
	private boolean isAnimating;

  /**
    Constructs a SceneFrame object that initializes the components.
  **/
	public SceneFrame() {
		frame = new JFrame();
		sc = new SceneCanvas();
		sc.setPreferredSize(new Dimension(800, 600));
		
		// Load the Audio File
		try {
			AudioInputStream audio = AudioSystem.getAudioInputStream(new File("phoenix-sound.wav"));
			clip = AudioSystem.getClip();
			clip.open(audio);
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
			e.printStackTrace();
		}
		
		// Button Listener
		startButton = new JButton("START ANIMATION");
		buttonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ae) {
				isAnimating = !isAnimating;
				if (isAnimating) {
					sc.startAnimation();
					startButton.setText("PAUSE ANIMATION");
					clip.setFramePosition(0);
					clip.start();
				} else {
					sc.stopAnimation();
					startButton.setText("RESUME ANIMATION");
				}
			}
		};
		startButton.addActionListener(buttonListener);
		isAnimating = false;
	}

  /**
    Sets up the GUI for the program.
  **/
	public void setUpGUI() {
		frame.setTitle("Midterm Project - Cai - Serrano");
		frame.setLayout(new BorderLayout());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		frame.add(sc);
		frame.add(startButton, BorderLayout.SOUTH);
		Sound sound = new Sound(clip);
		frame.addMouseListener(sound);
		
		frame.pack();
		frame.setVisible(true);
	}
}