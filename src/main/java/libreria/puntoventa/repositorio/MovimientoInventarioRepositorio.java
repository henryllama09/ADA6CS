package libreria.puntoventa.repositorio;

import libreria.puntoventa.dominio.MovimientoInventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoInventarioRepositorio extends JpaRepository<MovimientoInventario, Long> {
}