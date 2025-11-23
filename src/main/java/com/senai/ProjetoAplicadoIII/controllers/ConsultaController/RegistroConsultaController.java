package com.senai.ProjetoAplicadoIII.controllers.ConsultaController;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/registro-consulta")
public class RegistroConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @GetMapping("/{id}")
    public String exibirRegistroConsulta(HttpSession session, Model model, @PathVariable Long id) {
        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        ConsultaDto consulta = consultaService.buscarConsulta(id);
        model.addAttribute("consulta", consulta);

        return "registro-consulta";
    }

    @PostMapping("/{id}")
    public String registrarConsulta(@ModelAttribute("consulta") ConsultaDto consulta, RedirectAttributes redirectAttributes) {

        String retornoMensagem = consultaService.registrarConsulta(consulta);

        if(retornoMensagem == null) {
            retornoMensagem = "Registro realizado com sucesso!";
            redirectAttributes.addFlashAttribute("sucesso", retornoMensagem);
            return "redirect:/registro-consulta/" + consulta.getConsultaId();
        }else{
            redirectAttributes.addFlashAttribute("erro", retornoMensagem);
            return "redirect:/registro-consulta/" + consulta.getConsultaId();
        }

    }

}
