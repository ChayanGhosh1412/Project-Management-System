import javax.swing.SwingUtilities;
import ui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" PROJECT MANAGEMENT SYSTEM STARTED ");
        System.out.println("======================================");

        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });

    }
}