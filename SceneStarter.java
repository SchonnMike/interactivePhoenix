/**
  This SceneStarter class contains the main method/program.
  This class is responsible for the overall scene.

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
public class SceneStarter {

  /**
    Creates the SceneFrame object and sets up the GUI.

    @param args the command-line arguments
  **/
  public static void main(String[] args) {
    SceneFrame sf = new SceneFrame();
    sf.setUpGUI();
  }
}