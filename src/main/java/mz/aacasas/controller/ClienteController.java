
package mz.aacasas.controller;

import mz.aacasas.model.Casa;
import mz.aacasas.repository.CasaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ClienteController {

    @Autowired
    private CasaRepository casaRepository;

    @GetMapping("/cliente/dashboard")
    public String dashboardCliente(@RequestParam(required = false) String localizacao,
                                   @RequestParam(required = false) Double precoMin,
                                   @RequestParam(required = false) Double precoMax,
                                   Model model) {
        List<Casa> casas = casaRepository.findAll();

        if (localizacao != null && !localizacao.isEmpty()) {
            casas = casas.stream()
                    .filter(c -> c.getLocalizacao().toLowerCase().contains(localizacao.toLowerCase()))
                    .toList();
        }
        if (precoMin != null) {
            casas = casas.stream()
                    .filter(c -> c.getPreco() >= precoMin)
                    .toList();
        }
        if (precoMax != null) {
            casas = casas.stream()
                    .filter(c -> c.getPreco() <= precoMax)
                    .toList();
        }

        model.addAttribute("casas", casas);
        return "cliente-dashboard";
    }
}
