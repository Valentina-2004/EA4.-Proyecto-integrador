
package vista;

import javax.swing.*;
import java.awt.*;
import funcional.CalculadoraDescuento;
import conexion.ConexionBD;

public class VentanaVentas extends JFrame {

    private JTextField campoTotal;
    private JTextArea areaResultado;
    private JButton botonCalcular;

    private CalculadoraDescuento calculadora;

    public VentanaVentas() {

        calculadora = new CalculadoraDescuento();

        setTitle("Sistema de Ventas - Cálculo de Descuentos");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel etiqueta = new JLabel("Ingrese el total de la compra:");

        campoTotal = new JTextField();

        botonCalcular = new JButton("Calcular Descuento");

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);

        panel.add(etiqueta);
        panel.add(campoTotal);
        panel.add(botonCalcular);
        panel.add(new JScrollPane(areaResultado));

        add(panel);

        botonCalcular.addActionListener(e -> calcular());

        probarConexion();
    }

    private void calcular() {

        try {

            double total = Double.parseDouble(campoTotal.getText());

            if (total < 0) {
                areaResultado.setText("El valor no puede ser negativo.");
                return;
            }

            double descuento = calculadora.calcularDescuento(total);
            double totalFinal = calculadora.calcularTotalFinal(total);

            areaResultado.setText(
                "Total de compra: $" + total +
                "\nDescuento: $" + descuento +
                "\nTotal a pagar: $" + totalFinal
            );

        } catch (NumberFormatException e) {

            areaResultado.setText("Ingrese un valor numérico válido.");
        }
    }


private void probarConexion() {

    String mensaje = ConexionBD.probarConexion();

    areaResultado.setText(
        "Sistema iniciado.\n" + mensaje
    );
}

}