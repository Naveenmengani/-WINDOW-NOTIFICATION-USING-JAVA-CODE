import java.awt.*;
import javax.swing.*;

public final class Main {
    static String message(String[] args) {
        String text = String.join(" ", args).strip();
        return text.isBlank() ? "Your study break is due." : text;
    }

    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println(message(args));
            return;
        }
        SwingUtilities.invokeLater(() -> showNotification(message(args)));
    }

    private static void showNotification(String text) {
        JDialog popup = new JDialog((Frame) null, "Study reminder", false);
        popup.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        popup.setAlwaysOnTop(true);

        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        JTextArea body = new JTextArea(text, 3, 26);
        body.setWrapStyleWord(true);
        body.setLineWrap(true);
        body.setEditable(false);
        body.setOpaque(false);
        body.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        panel.add(new JScrollPane(body), BorderLayout.CENTER);

        JButton dismiss = new JButton("Dismiss");
        panel.add(dismiss, BorderLayout.SOUTH);
        popup.setContentPane(panel);
        popup.pack();
        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        popup.setLocation(screen.x + screen.width - popup.getWidth() - 12,
                          screen.y + screen.height - popup.getHeight() - 12);

        Timer timeout = new Timer(10_000, event -> popup.dispose());
        timeout.setRepeats(false);
        dismiss.addActionListener(event -> {
            timeout.stop();
            popup.dispose();
        });
        popup.setVisible(true);
        timeout.start();
    }
}
