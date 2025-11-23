package com.senai.ProjetoAplicadoIII.controllers.SecretarioController;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/secretario-detalhes")
public class SecretarioDetalhesController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/{id}")
    public String exibirDetalhesConsulta(HttpSession session, Model model, @PathVariable Long id) {
        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        UsuarioDto medico = usuarioService.buscarUsuario(id);
        model.addAttribute("secretario", medico);

        return "secretario-detalhes";
    }

}
