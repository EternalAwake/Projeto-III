package com.senai.ProjetoAplicadoIII.controllers.PacienteControllers;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.PacienteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cadastro-paciente")
public class CadastroPacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public String exibirTelaCadastroPaciente(HttpSession session, Model model) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        PacienteDto pacienteDto = new PacienteDto();
        model.addAttribute("pacienteDto", pacienteDto);
        return "cadastro-paciente";
    }

    @PostMapping
    public String cadastrarPaciente(@ModelAttribute("pacienteDto") PacienteDto pacienteDto, RedirectAttributes redirectAttributes) {

        String retorno = pacienteService.cadastrarPaciente(pacienteDto);

        if(retorno == null) {
            return "redirect:/pacientes";
        }else{
            redirectAttributes.addFlashAttribute("erro", retorno);
            return "redirect:/cadastro-paciente?erro";
        }

    }
}