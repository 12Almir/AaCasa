package mz.aacasas.controller;

import mz.aacasas.model.Casa;
import mz.aacasas.model.Proprietario;
import mz.aacasas.repository.CasaRepository;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.security.Principal;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/proprietario/casas")
public class CasaController {

    @Autowired
    private CasaRepository casaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private final String uploadDir = "uploads/";

    @GetMapping
    public String listarCasas(Model model, Principal principal) {
        Proprietario proprietario = (Proprietario) usuarioRepository.findByEmail(principal.getName());
        List<Casa> casas = casaRepository.findByProprietario(proprietario);
        model.addAttribute("casas", casas);
        return "casas";
    }

    @GetMapping("/nova")
    public String novaCasaForm(Model model) {
        model.addAttribute("casa", new Casa());
        return "nova_casa";
    }

    @PostMapping("/salvar")
    public String salvarCasa(@ModelAttribute Casa casa,
                             @RequestParam("imagemFile") MultipartFile imagem,
                             Principal principal) throws IOException {
        if (!imagem.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + imagem.getOriginalFilename();
            File file = new File(uploadDir + fileName);
            imagem.transferTo(file);
            casa.setImagem(fileName);
        }
        Proprietario proprietario = (Proprietario) usuarioRepository.findByEmail(principal.getName());
        casa.setProprietario(proprietario);
        casaRepository.save(casa);
        return "redirect:/proprietario/casas";
    }
}
