package com.senai.ProjetoAplicadoIII.controllers;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.DashboardDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping()
public class HomeController {

    @Autowired
    ConsultaService consultaService;

    @GetMapping("/home")
    public String medicoDashboard(Model model, HttpSession session) {

        //Sessão
        UsuarioModel usuarioDto = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuarioDto == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuarioDto);

        // 2. Buscar estatísticas (contagens)
        DashboardDto dashboardDto = consultaService.buscarEstatisticasDoDia(usuarioDto.getUsuarioId());
        model.addAttribute("dashboardDto", dashboardDto);

        // 3. Buscar consultas do dia
        List<ConsultaDto> consultasDoDia = consultaService.buscarConsultasDoDia(usuarioDto.getUsuarioId());
        model.addAttribute("consultasDoDia", consultasDoDia);

        return "home";
    }


}
