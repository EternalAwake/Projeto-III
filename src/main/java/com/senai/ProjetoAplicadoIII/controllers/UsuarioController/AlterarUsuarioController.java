package com.senai.ProjetoAplicadoIII.controllers.UsuarioController;

import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.repositories.UsuarioRepository;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/alterar-usuario")
public class AlterarUsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping()
    public String exibirAlterarUsuario(HttpSession session, Model model) {
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);
        return "alterar-usuario";
    }

    @PostMapping()
    public String salvarAlteracaoPerfil(
            @RequestParam String usuarioNome,
            @RequestParam String usuarioEmail,
            @RequestParam String usuarioSenha,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");

        try {
            // Verificação manual de email
            Optional<UsuarioModel> usuarioExistente = usuarioRepository.findByUsuarioEmail(usuarioEmail);
            if (usuarioExistente.isPresent() &&
                    !(usuarioExistente.get().getUsuarioId() == usuario.getUsuarioId())) {

                redirectAttributes.addFlashAttribute("erro",
                        "O e-mail " + usuarioEmail + " já está em uso. Por favor, escolha outro e-mail.");
                return "redirect:/alterar-usuario";
            }

            // Atualiza e salva
            usuario.setUsuarioNome(usuarioNome);
            usuario.setUsuarioEmail(usuarioEmail);
            usuario.setUsuarioSenha(usuarioSenha);

            usuarioService.salvarUsuario(usuario);

            session.setAttribute("usuarioDto", usuario);
            redirectAttributes.addFlashAttribute("sucesso",
                    "Perfil atualizado com sucesso!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro",
                    "Erro ao atualizar perfil: " + e.getMessage());
        }

        return "redirect:/alterar-usuario";
    }
}