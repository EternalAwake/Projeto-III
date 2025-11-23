package com.senai.ProjetoAplicadoIII.controllers;

import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession; // Importante para Spring Boot 3+
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    // Exibe a página de login
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // Seu template Thymeleaf de login
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String nomeDeUsuario,
                               @RequestParam("password") String senha,
                               HttpSession session) {

        UsuarioModel usuario = usuarioService.autenticar(nomeDeUsuario, senha);

        if (usuario != null) {
            session.setAttribute("usuarioDto", usuario);
            if(usuario.getUsuarioPapel().equals("Medico")){
                return "redirect:/home";
            }else{
                return "redirect:/consultas";
            }
        } else {
            return "redirect:/login?error";
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) { // <--- INJEÇÃO DA SESSÃO
        session.invalidate(); // Invalida (limpa) toda a sessão
        return "redirect:/login?logout";
    }
}