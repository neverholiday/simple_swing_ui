import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * A simple Java Swing UI example for teaching students.
 * Demonstrates basic components: JFrame, JPanel, JLabel, JTextField, and
 * JButton.
 */
public class SimpleUI extends JFrame {

    // Components are declared as class members so they can be accessed in event
    // handlers
    private JTextField nameField;
    private JLabel displayLabel;

    public SimpleUI() {
        // 1. Setup the basic window properties
        setTitle("Simple Greeting App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Center the window on screen

        // 2. Create a main panel with a Layout Manager
        // GridLayout(rows, cols, horizontalGap, verticalGap)
        JPanel mainPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 3. Add components to the panel

        // Step A: Input instruction
        mainPanel.add(new JLabel("Enter your name:"));

        // Step B: Text input field
        nameField = new JTextField();
        mainPanel.add(nameField);

        // Step C: Buttons panel (to put buttons side by side)
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton greetButton = new JButton("Greet Me");
        JButton clearButton = new JButton("Clear");
        buttonPanel.add(greetButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(new JButton("wow"));
        mainPanel.add(buttonPanel);

        // Step D: Result display label
        displayLabel = new JLabel("Welcome!", SwingConstants.CENTER);
        displayLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        mainPanel.add(displayLabel);

        // 4. Add Event Handling (ActionListeners)

        // Using lambda expression for the "Greet" button
        greetButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                displayLabel.setText("Please enter a name first!");
                displayLabel.setForeground(Color.RED);
            } else {
                displayLabel.setText("Hello, " + name + "! Nice to meet you.");
                displayLabel.setForeground(Color.BLUE);
            }
        });

        // Using lambda expression for the "Clear" button
        clearButton.addActionListener(e -> {
            nameField.setText("");
            displayLabel.setText("Welcome!");
            displayLabel.setForeground(Color.BLACK);
        });

        // 5. Add the main panel to the JFrame
        add(mainPanel);
    }
}
