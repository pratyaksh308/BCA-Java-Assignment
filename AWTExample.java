import java.awt.*;
import java.awt.event.*;

// 1. Create a Java application using Frame and implement ActionListener for event handling. [cite: 21, 27]
public class AWTExample extends Frame implements ActionListener {

    // 3. Declare the AWT controls. [cite: 23]
    Label nameLabel;
    TextField nameTextField;
    Button clickButton;

    // Mandatory: Use your name in at least one variable. 
    String yourName_appCreator = "Pratyaksh";

    // Constructor to set up the GUI
    public AWTExample() {
        // 2. Use a FlowLayout manager. 
        setLayout(new FlowLayout());

        // Initialize the controls
        nameLabel = new Label("Enter your name:");       // [cite: 25]
        nameTextField = new TextField(20);               // [cite: 24]
        clickButton = new Button("Click Me");            // [cite: 26]

        // Add the controls to the Frame
        add(nameLabel);
        add(nameTextField);
        add(clickButton);

        // 4. Add an ActionListener to the button. [cite: 27]
        clickButton.addActionListener(this);

        // Add a listener to handle the window closing event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Set Frame properties
        setTitle("AWT Demo by " + yourName_appCreator);
        setSize(400, 100);
        setVisible(true);
    }

    /**
     * 5. This method is called when the button is clicked. [cite: 28]
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // Get the text from the TextField
        String name = nameTextField.getText();
        // Print the text to the console
        System.out.println("Hello, " + name);
    }

    // Main method to create an instance of our AWT application
    public static void main(String[] args) {
        new AWTExample();
    }
}