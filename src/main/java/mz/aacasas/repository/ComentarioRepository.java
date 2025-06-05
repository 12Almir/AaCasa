package mz.aacasas.repository;

import mz.aacasas.model.Comentario;
import mz.aacasas.model.Casa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByCasa(Casa casa);
}
