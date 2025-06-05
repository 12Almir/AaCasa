
package mz.aacasas.controller;

import mz.aacasas.model.Usuario;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class PrincipalController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/principal")
    public String redirecionarPaginaPrincipal(Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName());

        if (usuario.getTipo().equalsIgnoreCase("PROPRIETARIO")) {
            return "redirect:/proprietario/dashboard";
        } else if (usuario.getTipo().equalsIgnoreCase("CLIENTE")) {
            return "redirect:/cliente/dashboard";
        }

        return "redirect:/login?error";
    }
}
