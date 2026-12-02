package libreria.puntoventa.repositorio;

import libreria.puntoventa.dominio.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepositorio extends JpaRepository<Venta, Long> {
}