package com.senai.ProjetoAplicadoIII.controllers.MedicoControllers;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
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
@RequestMapping("/cadastro-medico")
public class CadastroMedicoController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String exibirTelaCadastroMedico(HttpSession session, Model model) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        UsuarioDto usuarioDto = new UsuarioDto();
        model.addAttribute("medicoDto", usuarioDto);
        return "cadastro-medico";
    }

    @PostMapping
    public String cadastrarMedico(@ModelAttribute("medicoDto") UsuarioDto usuarioDto, RedirectAttributes redirectAttributes) {

        String retorno = usuarioService.cadastrarUsuario(usuarioDto);

        if(retorno == null) {
            return "redirect:/medicos";
        }else{
            redirectAttributes.addFlashAttribute("erro", retorno);
            return "redirect:/cadastro-medico?erro";
        }

    }

}
