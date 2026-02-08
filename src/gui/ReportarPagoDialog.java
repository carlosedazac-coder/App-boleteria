package gui;
import dto.Compra;
import logic.SistemaBoleteria;
import javax.swing.*;
import java.awt.*;

public class ReportarPagoDialog extends JDialog {
    public ReportarPagoDialog(Frame padre, SistemaBoleteria sistema) {
        super(padre, "Reportar Pago", true);
        setSize(300, 200);
        setLocationRelativeTo(padre);
        setLayout(new GridLayout(4, 2));

        JTextField tCed = new JTextField();
        JTextField tComp = new JTextField();

        add(new JLabel(" Cédula:")); add(tCed);
        add(new JLabel(" Comprobante:")); add(tComp);

        JButton btn = new JButton("Validar y Pagar");
        btn.addActionListener(e -> {
            Compra c = sistema.buscarReservaPorCedula(tCed.getText());
            if(c != null) {
                c.establecerNumeroComprobante(tComp.getText());
                c.establecerEstado("Pagada");
                sistema.guardarDatos();
                JOptionPane.showMessageDialog(this, "Pago Registrado");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Reserva no encontrada");
            }
        });
        add(new JLabel("")); add(btn);
    }
}