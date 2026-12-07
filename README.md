# Newton’s Second Law of Motion Calculator
VANIER COLLEGE
[ 420-SF3-RE ] Program Development in a Graphical Environment *Final Project*\
Teacher: Nagat Drawel\
Group: Patrick Huy The Tran (Team Leader),  Enzo Savaris, Daniel Haddadeen

## Project report
This project is a Newton's Second law of Motion Calculator that allows you to solve for Net force or Net Acceleration by adding vectors to a list and having the resultant vectors appear on a free body diagram towards the left side of the screen. This project serves as a tool for learning and allows users to better visualize the second law.
> [!TIP]
> <mark>***Highly recommended to use a modern IDE like (IntelliJ IDEA <ins>2026.X</ins>)***</mark> 
> To start the application, the user should open the NewtonsSecondLawMotionCalculator folder as a project in either NetBeans or **IntelliJ IDEA**. Download the Java SDK Version 26 and modify it in the Project Structure settings. Make sure to reload POM to ensure that all dependencies are downloaded. Once all dependences are loaded, you can run the program by clicking the run button (Green play button) or alternatively use the respective programs shortcuts (Shift + F10, IntelliJ) (Shift + F6, NetBeans).

Some Key functionalities include:
* Calculating the net force or net acceleration & adding mass
* Adding and removing force/acceleration vectors as one sees fit
* Observe different vectors position in a free body diagram
* Hovering over vectors in the free body diagram to further analyze them
* An information panel to provide more information on how to interract with the GUI
* Importing & exporting previous calculations for later use

### Teamwork Summary 
* Patrick Huy The Tran (Teamlead)
  1. Implemented and designed all of the graphical user interface, including the main app calculator window, hover panel and information window.
  2. Designed all the CSS and styling
  3. Implemented methods to update hover panel information
  4. Helped set up unit testing and bug fixes
  5. Managed Trello, Project submissions and GitHub organization

* Daniel Haddadeen
  1. Implemented all of the Calculator class logic and all backend math
  2. Implemented all of the backend logic for rendering vectors & designed the vectors
  3. Implemented Importing & Exporting features
  4. Implemented "Solve For" feature and its backend logic
  5. Patched major bugs in the application

* Enzo Savaris
  1. Implemented base CalculatorController handlers
  2. Implemented most unit tests for calculator methods
  3. Implemented base logic for creating the Net Result vector
  4. Implemented theme switching (dark & light mode) 
