
package mz.aacasas.controller;

import mz.aacasas.model.Casa;
import mz.aacasas.model.Proprietario;
import mz.aacasas.model.Usuario;
import mz.aacasas.repository.CasaRepository;
import mz.aacasas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.List;

@Controller
public class ProprietarioController {

    @Autowired
    private CasaRepository casaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/proprietario/dashboard")
    public String dashboardProprietario(Model model, Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName());
        if (!(usuario instanceof Proprietario)) {
            return "redirect:/login?erro=nao-autorizado";
        }
        Proprietario proprietario = (Proprietario) usuario;
        List<Casa> casasDoProprietario = casaRepository.findByProprietario(proprietario);
        model.addAttribute("casas", casasDoProprietario);
        return "proprietario-dashboard";
    }

    @GetMapping("/proprietario/adicionar")
    public String mostrarFormularioAdicionar() {
        return "proprietario-adicionar";
    }

    @PostMapping("/proprietario/adicionar")
    public String salvarCasa(@RequestParam("titulo") String titulo,
                             @RequestParam("localizacao") String localizacao,
                             @RequestParam("preco") double preco,
                             @RequestParam("imagem") MultipartFile imagemFile,
                             Principal principal) throws IOException {

        Usuario usuario = usuarioRepository.findByEmail(principal.getName());
        if (!(usuario instanceof Proprietario)) {
            return "redirect:/login?erro=nao-autorizado";
        }
        Proprietario proprietario = (Proprietario) usuario;

        String nomeImagem = imagemFile.getOriginalFilename();
        if (nomeImagem == null || nomeImagem.isBlank()) {
            return "redirect:/proprietario/adicionar?erro=imagem";
        }

        Path caminho = Paths.get("uploads/imagens/" + nomeImagem);
        Files.createDirectories(caminho.getParent());
        Files.write(caminho, imagemFile.getBytes());

        Casa casa = new Casa();
        casa.setTitulo(titulo);
        casa.setLocalizacao(localizacao);
        casa.setPreco(preco);
        casa.setImagem(nomeImagem);
        casa.setProprietario(proprietario);

        casaRepository.save(casa);
        return "redirect:/proprietario/dashboard";
    }

    @PostMapping("/proprietario/remover")
    public String removerCasa(@RequestParam("casaId") Long casaId, Principal principal) {
        Usuario usuario = usuarioRepository.findByEmail(principal.getName());
        if (usuario instanceof Proprietario) {
            Casa casa = casaRepository.findById(casaId).orElse(null);
            if (casa != null && casa.getProprietario().getId().equals(usuario.getId())) {
                casaRepository.delete(casa);
            }
        }
        return "redirect:/proprietario/dashboard";
    }
}
