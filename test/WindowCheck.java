import java.awt.Dialog;
import java.awt.Window;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;
import java.awt.image.BufferedImage;

/** Exercise the actual Swing window on a virtual display in CI. */
public class WindowCheck {
    public static void main(String[] args) throws Exception {
        Main.main(new String[]{"Review your Spring Boot notes"});
        SwingUtilities.invokeAndWait(() -> {
            for (Window window : Window.getWindows()) {
                if (window instanceof Dialog dialog && dialog.isShowing()
                        && dialog.getTitle().equals("Study reminder")) {
                    try {
                        var image = new BufferedImage(dialog.getWidth(), dialog.getHeight(),
                                BufferedImage.TYPE_INT_RGB);
                        var graphics = image.createGraphics();
                        dialog.paint(graphics);
                        graphics.dispose();
                        ImageIO.write(image, "png", new File("reminder.png"));
                    } catch (java.io.IOException ex) {
                        throw new AssertionError(ex);
                    }
                    return;
                }
            }
            throw new AssertionError("Missing reminder window");
        });
        Thread.sleep(11500);
        SwingUtilities.invokeAndWait(() -> {
            for (Window window : Window.getWindows()) {
                if (window.isShowing()) throw new AssertionError("Reminder did not close");
            }
        });
    }
}
