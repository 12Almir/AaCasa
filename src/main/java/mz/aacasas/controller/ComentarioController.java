package mz.aacasas.controller;

import mz.aacasas.model.Casa;
import mz.aacasas.model.Cliente;
import mz.aacasas.model.Comentario;
import mz.aacasas.repository.CasaRepository;
import mz.aacasas.repository.ComentarioRepository;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/comentarios")
public class ComentarioController {

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private CasaRepository casaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/adicionar/{casaId}")
    public String adicionarComentario(@PathVariable Long casaId,
                                      @RequestParam String texto,
                                      @RequestParam int estrelas,
                                      Principal principal) {
        Cliente cliente = (Cliente) usuarioRepository.findByEmail(principal.getName());
        Casa casa = casaRepository.findById(casaId).orElse(null);

        if (cliente != null && casa != null) {
            Comentario comentario = new Comentario();
            comentario.setCliente(cliente);
            comentario.setCasa(casa);
            comentario.setTexto(texto);
            comentario.setEstrelas(estrelas);
            comentario.setDataHora(LocalDateTime.now());
            comentarioRepository.save(comentario);
        }

        return "redirect:/cliente/casas/" + casaId;
    }
}
