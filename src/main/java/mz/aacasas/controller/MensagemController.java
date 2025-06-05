package mz.aacasas.controller;

import mz.aacasas.model.*;
import mz.aacasas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/mensagens")
public class MensagemController {

    @Autowired
    private MensagemRepository mensagemRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CasaRepository casaRepository;

    @PostMapping("/enviar/{casaId}")
    public String enviarMensagem(@PathVariable Long casaId,
                                  @RequestParam String conteudo,
                                  Principal principal) {
        Usuario remetente = usuarioRepository.findByEmail(principal.getName());
        Casa casa = casaRepository.findById(casaId).orElse(null);
        Usuario destinatario = casa != null ? casa.getProprietario() : null;

        if (remetente != null && destinatario != null) {
            Mensagem msg = new Mensagem();
            msg.setRemetente(remetente);
            msg.setDestinatario(destinatario);
            msg.setCasa(casa);
            msg.setConteudo(conteudo);
            msg.setDataHora(LocalDateTime.now());
            mensagemRepository.save(msg);
        }

        return "redirect:/cliente/casas/" + casaId;
    }

    @GetMapping("/caixa-entrada")
    public String mensagensRecebidas(Model model, Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName());
        List<Mensagem> mensagens = mensagemRepository.findByDestinatario(usuario);
        model.addAttribute("mensagens", mensagens);
        return "mensagens_recebidas";
    }

    @GetMapping("/enviadas")
    public String mensagensEnviadas(Model model, Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName());
        List<Mensagem> mensagens = mensagemRepository.findByRemetente(usuario);
        model.addAttribute("mensagens", mensagens);
        return "mensagens_enviadas";
    }
}
