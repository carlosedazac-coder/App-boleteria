package gui;
import dto.Compra;
import dto.Evento;
import logic.SistemaBoleteria;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EventosDisponiblesDialog extends JDialog {
    public EventosDisponiblesDialog(Frame padre, SistemaBoleteria sistema) {
        super(padre, "Eventos Disponibles", true);
        setSize(600, 300);
        setLocationRelativeTo(padre);

        String[] col = {"Fecha", "Nombre", "Zona A", "Zona B", "Zona C"};
        DefaultTableModel mod = new DefaultTableModel(col, 0);
        for(Evento e : sistema.obtenerEventos()) {
            mod.addRow(new Object[]{e.obtenerFecha(), e.obtenerNombre(), e.obtenerBoletasZonaA(), e.obtenerBoletasZonaB(), e.obtenerBoletasZonaC()});
        }

        JTable tabla = new JTable(mod);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnReservar = new JButton("Ir a Reserva");
        btnReservar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if(fila != -1) {
                String nombreE = tabla.getValueAt(fila, 1).toString();
                String fechaE = tabla.getValueAt(fila, 0).toString();
                new CompraDialog(padre, sistema, nombreE, fechaE).setVisible(true);
                dispose();
            }
        });
        add(btnReservar, BorderLayout.SOUTH);
    }
}
