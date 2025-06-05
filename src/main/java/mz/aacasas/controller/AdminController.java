package mz.aacasas.controller;

import mz.aacasas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private CasaRepository casaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ComentarioRepository comentarioRepository;

    @Autowired
    private ReservaRepository reservaRepository;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        long totalUsuarios = usuarioRepository.count();
        long totalCasas = casaRepository.count();
        long totalComentarios = comentarioRepository.count();
        long totalReservas = reservaRepository.count();

        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("totalCasas", totalCasas);
        model.addAttribute("totalComentarios", totalComentarios);
        model.addAttribute("totalReservas", totalReservas);

        return "admin_dashboard";
    }
}
