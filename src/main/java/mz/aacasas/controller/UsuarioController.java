package mz.aacasas.controller;

import mz.aacasas.model.Cliente;
import mz.aacasas.model.Proprietario;
import mz.aacasas.model.Usuario;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/cadastro")
    public String cadastroForm(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("proprietario", new Proprietario());
        return "cadastro";
    }

    @PostMapping("/cadastro/cliente")
    public String cadastrarCliente(@ModelAttribute Cliente cliente) {
        cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
        cliente.setRole("ROLE_CLIENTE");
        usuarioRepository.save(cliente);
        return "redirect:/login";
    }

    @PostMapping("/cadastro/proprietario")
    public String cadastrarProprietario(@ModelAttribute Proprietario proprietario) {
        proprietario.setSenha(passwordEncoder.encode(proprietario.getSenha()));
        proprietario.setRole("ROLE_PROPRIETARIO");
        usuarioRepository.save(proprietario);
        return "redirect:/login";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}
