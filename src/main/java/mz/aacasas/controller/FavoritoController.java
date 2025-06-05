package mz.aacasas.controller;

import mz.aacasas.model.Casa;
import mz.aacasas.model.Cliente;
import mz.aacasas.model.Favorito;
import mz.aacasas.repository.CasaRepository;
import mz.aacasas.repository.FavoritoRepository;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/cliente/favoritos")
public class FavoritoController {

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CasaRepository casaRepository;

    @PostMapping("/add/{casaId}")
    public String adicionarFavorito(@PathVariable Long casaId, Principal principal) {
        Cliente cliente = (Cliente) usuarioRepository.findByEmail(principal.getName());
        Casa casa = casaRepository.findById(casaId).orElse(null);

        if (cliente != null && casa != null) {
            Favorito favorito = new Favorito();
            favorito.setCliente(cliente);
            favorito.setCasa(casa);
            favoritoRepository.save(favorito);
        }

        return "redirect:/cliente/casas";
    }

    @GetMapping
    public String listarFavoritos(Principal principal, Model model) {
        Cliente cliente = (Cliente) usuarioRepository.findByEmail(principal.getName());
        List<Favorito> favoritos = favoritoRepository.findByCliente(cliente);
        model.addAttribute("favoritos", favoritos);
        return "favoritos";
    }
}
