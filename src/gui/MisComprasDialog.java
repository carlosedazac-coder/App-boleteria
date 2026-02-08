package gui;
import dto.Compra;
import logic.SistemaBoleteria;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Collections;
import java.util.List;

public class MisComprasDialog extends JDialog {
    public MisComprasDialog(Frame padre, SistemaBoleteria sistema) {
        super(padre, "Reporte de Compras", true);
        setSize(700, 400);
        setLocationRelativeTo(padre);

        String[] col = {"Evento", "Boletas", "Ubicación", "Valor", "Estado", "Fecha"};
        DefaultTableModel mod = new DefaultTableModel(col, 0);

        List<Compra> lista = sistema.obtenerCompras();
        Collections.sort(lista);

        for(Compra c : lista) {
            mod.addRow(new Object[]{c.obtenerNombreEvento(), c.obtenerNumeroBoletas(), c.obtenerZona(), c.obtenerValorTotal(), c.obtenerEstado(), c.obtenerFechaEvento()});
        }

        add(new JScrollPane(new JTable(mod)), BorderLayout.CENTER);
    }
}