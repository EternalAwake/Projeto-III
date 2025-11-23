package com.senai.ProjetoAplicadoIII.controllers.UsuarioController;

import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @GetMapping()
    public String exibirUsuarios(HttpSession session, Model model) {

        // 1. Tenta obter o usuário da sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");

        if (usuario == null) {
            // 2. SEGURANÇA MANUAL: Redireciona se não estiver logado
            return "redirect:/login";
        }

        // 3. Adiciona o usuário ao Model (para uso no Header e Sidebar)
        model.addAttribute("usuarioDto", usuario);

        return "usuario";
    }

}
