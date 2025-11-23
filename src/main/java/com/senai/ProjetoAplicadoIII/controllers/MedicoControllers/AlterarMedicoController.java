package com.senai.ProjetoAplicadoIII.controllers.MedicoControllers;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/alterar-medico")
public class AlterarMedicoController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/{id}")
    public String exibirAlterarPaciente(HttpSession session, Model model, @PathVariable Long id) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        UsuarioDto usuarioDto = usuarioService.buscarUsuario(id);
        model.addAttribute("medicoDto", usuarioDto);

        return "alterar-medico";
    }

    @PostMapping
    public String alterarMedico(@ModelAttribute("medicoDto") UsuarioDto usuarioDto, RedirectAttributes redirectAttributes) {
        String retornoMensagem = usuarioService.alterarMedico(usuarioDto);
        return "redirect:/medicos";
    }
}