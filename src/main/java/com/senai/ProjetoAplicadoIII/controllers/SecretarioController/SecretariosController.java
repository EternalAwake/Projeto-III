package com.senai.ProjetoAplicadoIII.controllers.SecretarioController;

import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/secretarios")
public class SecretariosController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping()
    public String exibirMedicos(HttpSession session,  Model model) {

        // 1. Tenta obter o usuário da sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");

        if (usuario == null) {
            // 2. SEGURANÇA MANUAL: Redireciona se não estiver logado
            return "redirect:/login";
        }

        // 3. Adiciona o usuário ao Model (para uso no Header e Sidebar)
        model.addAttribute("usuarioDto", usuario);

        List<UsuarioDto> usuarioDtoList = usuarioService.obterSecretarios();
        model.addAttribute("secretarios", usuarioDtoList);

        return "secretarios";
    }

    @DeleteMapping("/excluir/{id}")
    private ResponseEntity<String> excluirMedico(@PathVariable Long id) {
        boolean retorno = usuarioService.excluirSecretario(id);
        if(retorno) {
            return new ResponseEntity<>("Secretário excluído com sucesso.", HttpStatus.OK);
        }
        return new ResponseEntity<>("Erro ao excluir secretário.", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}