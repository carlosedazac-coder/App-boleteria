package gui;
import dto.Evento;
import logic.SistemaBoleteria;
import javax.swing.*;
import java.awt.*;

public class CrearEventoDialog extends JDialog {
    public CrearEventoDialog(Frame padre, SistemaBoleteria sistema) {
        super(padre, "Nuevo Evento", true);
        setSize(400, 400);
        setLocationRelativeTo(padre);
        setLayout(new GridLayout(9, 2));

        JTextField tNom = new JTextField(); JTextField tFec = new JTextField();
        JTextField tHor = new JTextField(); JTextField tLug = new JTextField();
        JTextField tPat = new JTextField();
        JTextField tA = new JTextField("200"); JTextField tB = new JTextField("100"); JTextField tC = new JTextField("50");

        add(new JLabel(" Nombre:")); add(tNom); add(new JLabel(" Fecha:")); add(tFec);
        add(new JLabel(" Hora:")); add(tHor); add(new JLabel(" Lugar:")); add(tLug);
        add(new JLabel(" Patrocinador:")); add(tPat);
        add(new JLabel(" Zona A (200):")); add(tA);
        add(new JLabel(" Zona B (100):")); add(tB);
        add(new JLabel(" Zona C (50):")); add(tC);

        JButton btn = new JButton("Guardar");
        btn.addActionListener(e -> {
            Evento ev = new Evento();
            ev.establecerNombre(tNom.getText()); ev.establecerFecha(tFec.getText());
            ev.establecerHora(tHor.getText()); ev.establecerLugar(tLug.getText());
            ev.establecerPatrocinador(tPat.getText());
            ev.establecerBoletasZonaA(Integer.parseInt(tA.getText()));
            ev.establecerBoletasZonaB(Integer.parseInt(tB.getText()));
            ev.establecerBoletasZonaC(Integer.parseInt(tC.getText()));
            sistema.registrarEvento(ev);
            dispose();
        });
        add(new JLabel("")); add(btn);
    }
}