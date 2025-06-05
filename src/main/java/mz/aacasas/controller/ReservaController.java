package mz.aacasas.controller;

import mz.aacasas.model.*;
import mz.aacasas.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CasaRepository casaRepository;

    @PostMapping("/criar/{casaId}")
    public String criarReserva(@PathVariable Long casaId,
                               @RequestParam String dataInicio,
                               @RequestParam String dataFim,
                               Principal principal) {
        Cliente cliente = (Cliente) usuarioRepository.findByEmail(principal.getName());
        Casa casa = casaRepository.findById(casaId).orElse(null);

        if (cliente != null && casa != null) {
            Reserva reserva = new Reserva();
            reserva.setCliente(cliente);
            reserva.setCasa(casa);
            reserva.setDataInicio(LocalDate.parse(dataInicio));
            reserva.setDataFim(LocalDate.parse(dataFim));
            reserva.setEstado("PENDENTE");
            reservaRepository.save(reserva);
        }

        System.out.println(casaId);
        System.out.println(dataInicio);
        System.out.println(dataFim);

        return "redirect:/cliente-dashboard";
    }

    @GetMapping("/cliente")
    public String listarReservasCliente(Principal principal, Model model) {
        Cliente cliente = (Cliente) usuarioRepository.findByEmail(principal.getName());
        List<Reserva> reservas = reservaRepository.findByCliente(cliente);
        model.addAttribute("reservas", reservas);
        return "reservas_cliente";
    }

    @GetMapping("/proprietario")
    public String listarReservasProprietario(Principal principal, Model model) {
        Proprietario proprietario = (Proprietario) usuarioRepository.findByEmail(principal.getName());
        List<Casa> casas = casaRepository.findByProprietario(proprietario);
        model.addAttribute("casas", casas);
        return "reservas_proprietario";
    }

    @PostMapping("/atualizar/{id}")
    public String atualizarEstadoReserva(@PathVariable Long id, @RequestParam String estado) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva != null) {
            reserva.setEstado(estado);
            reservaRepository.save(reserva);
        }
        return "redirect:/reservas/proprietario";
    }
}
