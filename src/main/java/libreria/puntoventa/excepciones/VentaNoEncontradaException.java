package libreria.puntoventa.excepciones;

public class VentaNoEncontradaException extends RuntimeException {
    public VentaNoEncontradaException(Long id) {
        super("Venta no encontrada con id " + id);
    }
}