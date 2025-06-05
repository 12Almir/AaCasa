package mz.aacasas.repository;

import mz.aacasas.model.Mensagem;
import mz.aacasas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
    List<Mensagem> findByDestinatario(Usuario destinatario);
    List<Mensagem> findByRemetente(Usuario remetente);
}
