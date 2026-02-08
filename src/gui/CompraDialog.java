package gui;
import dto.Compra;
import logic.SistemaBoleteria;
import javax.swing.*;
import java.awt.*;

public class CompraDialog extends JDialog {
    public CompraDialog(Frame padre, SistemaBoleteria sistema, String nomEvento, String fechaE) {
        super(padre, "Comprar Boletas", true);
        setSize(350, 300);
        setLocationRelativeTo(padre);
        setLayout(new GridLayout(6, 2));

        JComboBox<String> z = new JComboBox<>(new String[]{"Zona A", "Zona B", "Zona C"});
        JTextField cant = new JTextField();
        JComboBox<String> pago = new JComboBox<>(new String[]{"Tarjeta de Crédito", "Débito", "PSE"});

        add(new JLabel(" Evento:")); add(new JLabel(nomEvento));
        add(new JLabel(" Zona:")); add(z);
        add(new JLabel(" Cantidad (Max 10):")); add(cant);
        add(new JLabel(" Pago:")); add(pago);

        JButton btn = new JButton("Reservar");
        btn.addActionListener(e -> {
            int n = Integer.parseInt(cant.getText());
            if(n > 10) { JOptionPane.showMessageDialog(this, "Máximo 10 boletas"); return; }

            Compra c = new Compra();
            c.establecerNombreEvento(nomEvento);
            c.establecerFechaEvento(fechaE);
            c.establecerZona(z.getSelectedItem().toString());
            c.establecerNumeroBoletas(n);
            c.establecerMetodoPago(pago.getSelectedItem().toString());
            c.establecerCedulaComprador(sistema.obtenerUsuarioActual().obtenerCedula());
            c.establecerNombreComprador(sistema.obtenerUsuarioActual().obtenerNombre());
            c.establecerValorTotal(n * 50000); // Precio base académico

            sistema.registrarCompra(c);
            JOptionPane.showMessageDialog(this, "Reservado por 24 horas");
            dispose();
        });
        add(new JLabel("")); add(btn);
    }
}