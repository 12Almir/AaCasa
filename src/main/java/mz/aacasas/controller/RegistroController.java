package mz.aacasas.controller;

import mz.aacasas.model.Cliente;
import mz.aacasas.model.Proprietario;
import mz.aacasas.model.Usuario;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/registro")
    public String mostrarFormulario() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@RequestParam("nome") String nome,
                                   @RequestParam("email") String email,
                                   @RequestParam("senha") String senha,
                                   @RequestParam("tipo") String tipo) {

        if (usuarioRepository.findByEmail(email) != null) {
            return "redirect:/registro?erro=email";
        }

        Usuario usuario;
        if ("CLIENTE".equalsIgnoreCase(tipo)) {
            Cliente cliente = new Cliente();
            cliente.setRole("ROLE_CLIENTE");
            usuario = cliente;
        } else {
            Proprietario proprietario = new Proprietario();
            proprietario.setRole("ROLE_PROPRIETARIO");
            usuario = proprietario;
        }

        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode(senha));

        usuarioRepository.save(usuario);

        return "redirect:/login";
    }
}
