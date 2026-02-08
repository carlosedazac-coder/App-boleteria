package logic;
import dto.*;
import java.io.*;
import java.util.*;

public class SistemaBoleteria {
    private List<Evento> eventos;
    private List<Compra> compras;
    private Usuario usuarioActual;
    private int horasLimite = 24;

    public SistemaBoleteria() {
        eventos = new ArrayList<>();
        compras = new ArrayList<>();
        cargarConfiguracion();
        cargarDatos();
        verificarExpiracion();
    }

    private void cargarConfiguracion() {
        Properties p = new Properties();
        try (InputStream is = new FileInputStream("config.properties")) {
            p.load(is);
            horasLimite = Integer.parseInt(p.getProperty("tiempo.reserva", "24"));
        } catch (IOException e) {
            // Si no existe, crea uno por defecto
            try {
                p.setProperty("tiempo.reserva", "24");
                p.store(new FileOutputStream("config.properties"), null);
            } catch (IOException ex) {}
        }
    }

    public void verificarExpiracion() {
        long ahora = System.currentTimeMillis();
        long limiteMilis = horasLimite * 3600000L;
        for (Compra c : compras) {
            if (c.obtenerEstado().equals("Reservada")) {
                if (ahora - c.obtenerTimestampReserva() > limiteMilis) {
                    c.establecerEstado("Cancelada");
                }
            }
        }
    }

    public void registrarEvento(Evento e) { eventos.add(e); guardarDatos(); }
    public void registrarCompra(Compra c) { compras.add(c); guardarDatos(); }

    public Compra buscarReservaPorCedula(String cedula) {
        for (Compra c : compras) {
            if (c.obtenerCedulaComprador().equals(cedula) && c.obtenerEstado().equals("Reservada")) {
                return c;
            }
        }
        return null;
    }

    public void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("datos.dat"))) {
            oos.writeObject(eventos);
            oos.writeObject(compras);
        } catch (IOException e) { e.printStackTrace(); }
    }

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        File f = new File("datos.dat");
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                eventos = (List<Evento>) ois.readObject();
                compras = (List<Compra>) ois.readObject();
            } catch (Exception e) {}
        }
    }

    public List<Evento> obtenerEventos() { return eventos; }
    public List<Compra> obtenerCompras() { return compras; }
    public Usuario obtenerUsuarioActual() { return usuarioActual; }
    public void establecerUsuarioActual(Usuario u) { this.usuarioActual = u; }
}