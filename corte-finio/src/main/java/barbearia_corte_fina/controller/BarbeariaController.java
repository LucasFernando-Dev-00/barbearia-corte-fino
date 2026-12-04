package barbearia_corte_fina.controller;


import barbearia_corte_fina.model.Agendamento;
import barbearia_corte_fina.model.Servico;
import barbearia_corte_fina.model.Usuario;
import barbearia_corte_fina.repository.AgendamentoRepository;
import barbearia_corte_fina.repository.ServicoRepository;
import barbearia_corte_fina.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BarbeariaController {

    private final UsuarioRepository usuarioRepo;
    private final ServicoRepository servicoRepo;
    private final AgendamentoRepository agendamentoRepo;

    public BarbeariaController(UsuarioRepository usuarioRepo, ServicoRepository servicoRepo, AgendamentoRepository agendamentoRepo) {
        this.usuarioRepo = usuarioRepo;
        this.servicoRepo = servicoRepo;
        this.agendamentoRepo = agendamentoRepo;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(Usuario usuario, RedirectAttributes attr) {
        if (usuarioRepo.existsByEmail(usuario.getEmail())) {
            attr.addFlashAttribute("erro", "E-mail já cadastrado!");
            return "redirect:/login";
        }
        usuarioRepo.save(usuario);
        attr.addFlashAttribute("sucesso", "Cadastro realizado! Faça seu login.");
        return "redirect:/login";
    }

    @PostMapping("/entrar")
    public String entrar(@RequestParam String email, @RequestParam String senha, HttpSession session, RedirectAttributes attr) {
        return usuarioRepo.findByEmailAndSenha(email, senha)
                .map(u -> {
                    session.setAttribute("usuarioLogado", u);
                    return "redirect:/agendamento";
                })
                .orElseGet(() -> {
                    attr.addFlashAttribute("erro", "E-mail ou senha inválidos.");
                    return "redirect:/login";
                });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/servicos")
    public String servicos(Model model) {
        model.addAttribute("servicos", servicoRepo.findAll());
        return "servicos";
    }

    @GetMapping("/agendamento")
    public String agendamentoPage(HttpSession session, Model model, RedirectAttributes attr) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            attr.addFlashAttribute("erro", "Faça login para agendar um horário.");
            return "redirect:/login";
        }
        model.addAttribute("servicos", servicoRepo.findAll());
        model.addAttribute("agendamentos", agendamentoRepo.findByUsuarioIdUsuarioOrderByIdAgendamentoDesc(usuario.getIdUsuario()));
        return "agendamento";
    }

    @PostMapping("/agendamento")
    public String criarAgendamento(@RequestParam Long servicoId, @RequestParam String data, @RequestParam String hora, HttpSession session, RedirectAttributes attr) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) return "redirect:/login";

        Servico servico = servicoRepo.findById(servicoId).orElseThrow();
        Agendamento ag = new Agendamento();
        ag.setUsuario(usuario);
        ag.setServico(servico);
        ag.setDataHora(data + " " + hora);
        ag.setStatus("Agendado");

        agendamentoRepo.save(ag);
        attr.addFlashAttribute("sucesso", "Agendamento confirmado com sucesso!");
        return "redirect:/agendamento";
    }

    @GetMapping("/cancelar/{id}")
    public String cancelarAgendamento(@PathVariable Long id, HttpSession session, RedirectAttributes attr) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) return "redirect:/login";

        agendamentoRepo.findById(id).ifPresent(ag -> {
            if (ag.getUsuario().getIdUsuario().equals(usuario.getIdUsuario())) {
                ag.setStatus("Cancelado");
                agendamentoRepo.save(ag);
            }
        });
        attr.addFlashAttribute("sucesso", "Agendamento cancelado.");
        return "redirect:/agendamento";
    }
}
