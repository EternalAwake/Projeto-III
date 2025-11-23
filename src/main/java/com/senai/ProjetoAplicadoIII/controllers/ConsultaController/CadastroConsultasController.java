package com.senai.ProjetoAplicadoIII.controllers.ConsultaController;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import com.senai.ProjetoAplicadoIII.services.PacienteService;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/cadastro-consulta")
public class CadastroConsultasController {

    @Autowired
    private ConsultaService consultaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public String exibirTelaCadastroConsulta(HttpSession session, Model model) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        List<PacienteDto> pacientes = pacienteService.buscarPacientes();
        model.addAttribute("pacientes", pacientes);

        List<UsuarioDto> medicos = usuarioService.obterMedicos();
        model.addAttribute("medicos", medicos);

        ConsultaDto consultaDto = new ConsultaDto();
        model.addAttribute("consultaDto", consultaDto);
        return "cadastro-consulta";
    }

    @PostMapping
    public String cadastrarConsulta(@ModelAttribute("consultaDto") ConsultaDto consultaDto, RedirectAttributes redirectAttributes) {

        String retorno = consultaService.cadastrarConsulta(consultaDto);

        if(retorno == null) {
            return "redirect:/consultas";
        }else{
            redirectAttributes.addFlashAttribute("erro", retorno);
            return "redirect:/cadastro-consulta?erro";
        }

    }

}
