package gui;
import dto.Usuario;
import logic.SistemaBoleteria;
import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {
    public LoginDialog(SistemaBoleteria sistema) {
        setTitle("Identificación de Usuario");
        setSize(300, 250);
        setModal(true);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 5, 5));

        JTextField txtNombre = new JTextField();
        JTextField txtCedula = new JTextField();
        JTextField txtCorreo = new JTextField();
        JButton btnEntrar = new JButton("Entrar");

        add(new JLabel(" Nombre:")); add(txtNombre);
        add(new JLabel(" Cédula:")); add(txtCedula);
        add(new JLabel(" Correo:")); add(txtCorreo);
        add(new JLabel("")); add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            if(!txtNombre.getText().isEmpty() && !txtCedula.getText().isEmpty()) {
                sistema.establecerUsuarioActual(new Usuario(txtNombre.getText(), txtCedula.getText(), txtCorreo.getText()));
                dispose();
            }
        });
    }
}