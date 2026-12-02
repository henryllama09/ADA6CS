package libreria.puntoventa.servicio;

import libreria.puntoventa.dominio.*;
import libreria.puntoventa.excepciones.*;
import libreria.puntoventa.repositorio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentaServicioTest {

    @Mock
    private ProductoRepositorio productoRepositorio;
    
    @Mock
    private VentaRepositorio ventaRepositorio;
    
    @Mock
    private MovimientoInventarioRepositorio movimientoInventarioRepositorio;
    
    @InjectMocks
    private VentaServicio ventaServicio;

    private Producto libro;

    @BeforeEach
    void setUp() {
        libro = new Producto();
        libro.setId(1L);
        libro.setNombre("Java Efectivo");
        libro.setPrecio(new BigDecimal("50.00"));
        libro.setStock(10);
        libro.setActivo(true);
    }

    @Test
    void testRegistrarVenta_Exitoso() {
        when(productoRepositorio.findById(1L)).thenReturn(Optional.of(libro));
        when(ventaRepositorio.save(any(Venta.class))).thenAnswer(i -> i.getArgument(0));

        Venta v = ventaServicio.registrarVenta(List.of(new VentaServicio.ItemVenta(1L, 2)), "cajero1");

        assertEquals(new BigDecimal("100.00"), v.getTotal());
        assertEquals(EstadoVenta.REGISTRADA, v.getEstado());
        assertEquals(8, libro.getStock());
        verify(movimientoInventarioRepositorio, times(1)).save(any(MovimientoInventario.class));
    }

    @Test
    void testRegistrarVenta_StockInsuficiente() {
        libro.setStock(1);
        when(productoRepositorio.findById(1L)).thenReturn(Optional.of(libro));

        assertThrows(StockInsuficienteException.class, () -> {
            ventaServicio.registrarVenta(List.of(new VentaServicio.ItemVenta(1L, 2)), "cajero1");
        });

        verify(ventaRepositorio, never()).save(any());
        verify(movimientoInventarioRepositorio, never()).save(any());
    }

    @Test
    void testCancelarVenta_Exitoso() {
        DetalleVenta detalle = new DetalleVenta();
        detalle.setProducto(libro);
        detalle.setCantidad(2);
        detalle.setPrecioUnitario(new BigDecimal("50.00"));

        Venta venta = new Venta();
        venta.setId(10L);
        venta.setEstado(EstadoVenta.REGISTRADA);
        venta.addDetalle(detalle);
        libro.setStock(8);

        when(ventaRepositorio.findById(10L)).thenReturn(Optional.of(venta));
        when(ventaRepositorio.save(any(Venta.class))).thenAnswer(i -> i.getArgument(0));

        Venta v = ventaServicio.cancelarVenta(10L, "admin");

        assertEquals(EstadoVenta.CANCELADA, v.getEstado());
        assertEquals(10, libro.getStock());
        verify(movimientoInventarioRepositorio, times(1)).save(any(MovimientoInventario.class));
    }
}