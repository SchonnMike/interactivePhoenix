import java.awt.event.*;
import javax.sound.sampled.*;

/**
    This Sound class implements the MouseListener interface.
    Sound is produced when the mouse is clicked.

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

public class Sound implements MouseListener {
    private Clip clip;

    /**
        Constructs a Sound object with the specified sound clip.

        @param clip the sound clip to be played when clicked
    **/

    public Sound(Clip clip) {
        this.clip = clip;
    }

    /**
        Plays the sound clip from the beginning when the mouse is clicked.

        @param e the MouseEvent when the mouse is clicked
    **/
    @Override
    public void mouseClicked(MouseEvent e) { // plays the sound when clicked
        clip.setFramePosition(0); // rewind to the beginning
        clip.start();
    }

    /**
        This method is not used and does nothing.

        @param e the MouseEvent when the mouse is entered
    **/
    @Override
    public void mouseEntered(MouseEvent e) {}

    /**
        This method is not used and does nothing.

        @param e the MouseEvent when the mouse is exited
    **/
    @Override
    public void mouseExited(MouseEvent e) {}

    /**
        This method is not used and does nothing.

        @param e the MouseEvent when the mouse is pressed
    **/
    @Override
    public void mousePressed(MouseEvent e) {}

    /**
        This method is not used and does nothing.

        @param e the MouseEvent when the mouse is released
    **/
    @Override
    public void mouseReleased(MouseEvent e) {}
}