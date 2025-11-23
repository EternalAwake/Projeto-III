package com.senai.ProjetoAplicadoIII.controllers.PacienteControllers;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.PacienteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/paciente-detalhes")
public class PacienteDetalhesController {

    @Autowired
    PacienteService pacienteService;

    @GetMapping("/{id}")
    public String mostrarDetalhesPaciente(@PathVariable Long id, Model model, HttpSession session) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        PacienteDto pacienteDto = pacienteService.buscarPaciente(id);
        if (pacienteDto == null) {
            return "redirect:/pacientes";
        }
        model.addAttribute("pacienteDto", pacienteDto);

        return "paciente-detalhes";
    }

}
