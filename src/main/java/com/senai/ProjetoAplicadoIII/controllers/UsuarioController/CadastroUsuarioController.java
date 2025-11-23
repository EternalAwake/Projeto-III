package com.senai.ProjetoAplicadoIII.controllers.UsuarioController;

import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cadastro-usuario")
public class CadastroUsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @GetMapping()
    public String exibirLogin(Model model) {

        UsuarioDto usuarioDto = new UsuarioDto();
        model.addAttribute("usuarioDto", usuarioDto);
        return "cadastro-usuario";
    }

    @PostMapping
    public String CadastrarUsuario(@ModelAttribute("usuarioDto") UsuarioDto usuarioDto, RedirectAttributes redirectAttributes) {

        String mensagemRetorno = usuarioService.cadastrarUsuario(usuarioDto);

        if (mensagemRetorno != null) {
            redirectAttributes.addFlashAttribute("erro", mensagemRetorno);
            return "redirect:/cadastro-usuario?erro";
        } else {
            redirectAttributes.addFlashAttribute("sucesso", "Usuário cadastrado com sucesso! Faça seu login.");
            return "redirect:/cadastro-usuario?sucesso";
        }
    }

}
