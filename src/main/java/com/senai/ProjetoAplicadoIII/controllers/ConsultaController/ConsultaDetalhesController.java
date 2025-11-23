package com.senai.ProjetoAplicadoIII.controllers.ConsultaController;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/consulta-detalhes")
public class ConsultaDetalhesController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping("/{id}")
    public String exibirDetalhesConsulta(HttpSession session, Model model, @PathVariable Long id) {
        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        ConsultaDto consulta = consultaService.buscarConsulta(id);
        model.addAttribute("consulta", consulta);

        return "consulta-detalhes";
    }

}
