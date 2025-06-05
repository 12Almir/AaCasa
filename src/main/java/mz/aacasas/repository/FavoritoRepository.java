package mz.aacasas.repository;

import mz.aacasas.model.Favorito;
import mz.aacasas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoritoRepository extends JpaRepository<Favorito, Long> {
    List<Favorito> findByCliente(Cliente cliente);
}
