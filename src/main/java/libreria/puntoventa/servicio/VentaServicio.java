package libreria.puntoventa.servicio;

import libreria.puntoventa.dominio.*;
import libreria.puntoventa.excepciones.*;
import libreria.puntoventa.repositorio.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VentaServicio {

    private final ProductoRepositorio productoRepositorio;
    private final VentaRepositorio ventaRepositorio;
    private final MovimientoInventarioRepositorio movimientoInventarioRepositorio;

    public VentaServicio(ProductoRepositorio productoRepositorio,
                         VentaRepositorio ventaRepositorio,
                         MovimientoInventarioRepositorio movimientoInventarioRepositorio) {
        this.productoRepositorio = productoRepositorio;
        this.ventaRepositorio = ventaRepositorio;
        this.movimientoInventarioRepositorio = movimientoInventarioRepositorio;
    }

    public record ItemVenta(Long productoId, Integer cantidad) { }

    @Transactional
    public Venta registrarVenta(List<ItemVenta> items, String usuario) {
        if (items == null || items.isEmpty()) {
            throw new VentaSinProductosException();
        }

        Venta venta = new Venta();
        venta.setEstado(EstadoVenta.REGISTRADA);
        venta.setUsuarioRegistro(usuario);

        for (ItemVenta item : items) {
            procesarItemVenta(item, venta, usuario);
        }

        return ventaRepositorio.save(venta);
    }

    private void procesarItemVenta(ItemVenta item, Venta venta, String usuario) {
        Producto producto = productoRepositorio.findById(item.productoId())
                .orElseThrow(() -> new ProductoNoEncontradoException(item.productoId()));

        if (!producto.isActivo()) {
            throw new ProductoInactivoException(producto.getId());
        }

        producto.descontarStock(item.cantidad());

        DetalleVenta detalle = new DetalleVenta();
        detalle.setProducto(producto);
        detalle.setCantidad(item.cantidad());
        detalle.setPrecioUnitario(producto.getPrecio());
        venta.addDetalle(detalle);

        MovimientoInventario mov = MovimientoInventario.crear(
                producto, TipoMovimiento.SALIDA, item.cantidad(),
                MovimientoInventario.MOTIVO_VENTA, usuario);
        movimientoInventarioRepositorio.save(mov);
    }

    @Transactional
    public Venta cancelarVenta(Long ventaId, String usuario) {
        Venta venta = ventaRepositorio.findById(ventaId)
                .orElseThrow(() -> new VentaNoEncontradaException(ventaId));

        if (venta.getEstado() == EstadoVenta.CANCELADA) {
            throw new VentaYaCanceladaException(ventaId);
        }

        for (DetalleVenta detalle : venta.getDetalles()) {
            Producto producto = detalle.getProducto();
            producto.incrementarStock(detalle.getCantidad());

            MovimientoInventario mov = MovimientoInventario.crear(
                    producto, TipoMovimiento.ENTRADA, detalle.getCantidad(),
                    MovimientoInventario.MOTIVO_CANCELACION + ventaId, usuario);
            movimientoInventarioRepositorio.save(mov);
        }

        venta.setEstado(EstadoVenta.CANCELADA);
        return ventaRepositorio.save(venta);
    }
}