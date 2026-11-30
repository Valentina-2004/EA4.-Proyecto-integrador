
import javax.swing.SwingUtilities;
import vista.VentanaVentas;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VentanaVentas ventana = new VentanaVentas();

            ventana.setVisible(true);

        });
    }
}
