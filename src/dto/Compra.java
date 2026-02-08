package dto;
import java.io.Serializable;

public class Compra implements Serializable, Comparable<Compra> {
    private static final long serialVersionUID = 1L;
    private String nombreEvento;
    private String zona;
    private int numeroBoletas;
    private String metodoPago;
    private String cedulaComprador;
    private String nombreComprador;
    private String estado; // "Reservada", "Pagada", "Cancelada"
    private long timestampReserva;
    private String numeroComprobante;
    private String fechaEvento;
    private double valorTotal;

    public Compra() {
        this.estado = "Reservada";
        this.timestampReserva = System.currentTimeMillis();
    }

    public String obtenerNombreEvento() { return nombreEvento; }
    public void establecerNombreEvento(String n) { this.nombreEvento = n; }
    public String obtenerZona() { return zona; }
    public void establecerZona(String z) { this.zona = z; }
    public int obtenerNumeroBoletas() { return numeroBoletas; }
    public void establecerNumeroBoletas(int n) { this.numeroBoletas = n; }
    public String obtenerEstado() { return estado; }
    public void establecerEstado(String e) { this.estado = e; }
    public String obtenerCedulaComprador() { return cedulaComprador; }
    public void establecerCedulaComprador(String c) { this.cedulaComprador = c; }
    public String obtenerNombreComprador() { return nombreComprador; }
    public void establecerNombreComprador(String n) { this.nombreComprador = n; }
    public long obtenerTimestampReserva() { return timestampReserva; }
    public void establecerNumeroComprobante(String n) { this.numeroComprobante = n; }
    public String obtenerFechaEvento() { return fechaEvento; }
    public void establecerFechaEvento(String f) { this.fechaEvento = f; }
    public double obtenerValorTotal() { return valorTotal; }
    public void establecerValorTotal(double v) { this.valorTotal = v; }
    public void establecerMetodoPago(String m) { this.metodoPago = m; }

    @Override
    public int compareTo(Compra otra) {
        return Long.compare(otra.timestampReserva, this.timestampReserva);
    }
}