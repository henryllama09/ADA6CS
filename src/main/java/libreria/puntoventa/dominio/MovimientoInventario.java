package libreria.puntoventa.dominio;

import jakarta.persistence.*;

@Entity
@Table(name = "movimientos_inventario")
public class MovimientoInventario {
    public static final String MOTIVO_VENTA = "Venta";
    public static final String MOTIVO_CANCELACION = "Cancelación de venta ";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Enumerated(EnumType.STRING)
    private TipoMovimiento tipo;

    private Integer cantidad;
    private String motivo;
    private String usuario;

    public static MovimientoInventario crear(Producto producto, TipoMovimiento tipo, Integer cantidad, String motivo, String usuario) {
        MovimientoInventario mov = new MovimientoInventario();
        mov.producto = producto;
        mov.tipo = tipo;
        mov.cantidad = cantidad;
        mov.motivo = motivo;
        mov.usuario = usuario;
        return mov;
    }

    public MovimientoInventario() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public TipoMovimiento getTipo() { return tipo; }
    public void setTipo(TipoMovimiento tipo) { this.tipo = tipo; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
}