package libreria.puntoventa.repositorio;

import libreria.puntoventa.dominio.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
}