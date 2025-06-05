package mz.aacasas.repository;

import mz.aacasas.model.Casa;
import mz.aacasas.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CasaRepository extends JpaRepository<Casa, Long> {
    List<Casa> findByProprietario(Proprietario proprietario);
}
