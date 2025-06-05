package mz.aacasas.repository;

import mz.aacasas.model.Reserva;
import mz.aacasas.model.Casa;
import mz.aacasas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByCliente(Cliente cliente);
    List<Reserva> findByCasa(Casa casa);
}
