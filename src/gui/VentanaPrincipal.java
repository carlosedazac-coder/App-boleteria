package gui;
import logic.SistemaBoleteria;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private SistemaBoleteria sistema;

    public VentanaPrincipal(SistemaBoleteria sistema) {
        this.sistema = sistema;
        setTitle("Sistema de Boletería - Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel lblUser = new JLabel("Bienvenido: " + sistema.obtenerUsuarioActual().obtenerNombre(), SwingConstants.CENTER);
        JButton btnCrear = new JButton("Crear Evento");
        JButton btnDisponibles = new JButton("Eventos Disponibles");
        JButton btnPago = new JButton("Reportar Pago");
        JButton btnCompras = new JButton("Mis Compras");
        JButton btnSalir = new JButton("Salir");

        add(lblUser); add(btnCrear); add(btnDisponibles); add(btnPago); add(btnCompras); add(btnSalir);

        btnCrear.addActionListener(e -> new CrearEventoDialog(this, sistema).setVisible(true));
        btnDisponibles.addActionListener(e -> new EventosDisponiblesDialog(this, sistema).setVisible(true));
        btnPago.addActionListener(e -> new ReportarPagoDialog(this, sistema).setVisible(true));
        btnCompras.addActionListener(e -> new MisComprasDialog(this, sistema).setVisible(true));
        btnSalir.addActionListener(e -> System.exit(0));
    }
}