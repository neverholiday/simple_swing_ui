import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Swing UIs should be started on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            SimpleUI frame = new SimpleUI();
            frame.setVisible(true);
        });
    }
}
