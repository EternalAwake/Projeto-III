package com.senai.ProjetoAplicadoIII.controllers.PacienteControllers;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.PacienteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/alterar-paciente")
public class AlterarPacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/{id}")
    public String exibirAlterarPaciente(HttpSession session, Model model, @PathVariable Long id) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        PacienteDto pacienteDto = pacienteService.buscarPaciente(id);
        model.addAttribute("pacienteDto", pacienteDto);

        return "alterar-paciente";
    }

    @PostMapping
    public String alterarPaciente(@ModelAttribute("pacienteDto") PacienteDto pacienteDto, RedirectAttributes redirectAttributes) {

        String retornoMensagem = pacienteService.alterarPaciente(pacienteDto);

        if(retornoMensagem == null) {
            return "redirect:/pacientes";
        }else{
            redirectAttributes.addFlashAttribute("erro", retornoMensagem);
            return "redirect:/alterar-paciente?erro";
        }
    }

}