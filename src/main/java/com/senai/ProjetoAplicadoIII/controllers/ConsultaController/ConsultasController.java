package com.senai.ProjetoAplicadoIII.controllers.ConsultaController;

import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.ConsultaModel;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.ConsultaService;
import com.senai.ProjetoAplicadoIII.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/consultas")
public class ConsultasController {

    @Autowired
    private ConsultaService consultaService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarConsultas(HttpSession session, Model model) {
        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        List<ConsultaDto> consultas;

        if ("Medico".equalsIgnoreCase(usuario.getUsuarioPapel())) {
            long medicoId = usuario.getUsuarioId();
            consultas = consultaService.buscarConsultasPorMedico(medicoId);
        } else {
            consultas = consultaService.buscarConsultas();
        }

        model.addAttribute("consultas", consultas);

        return "consultas";
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluirConsulta(@PathVariable Long id) {
        boolean retorno = consultaService.excluirConsulta(id);
        if(retorno) {
            return new ResponseEntity<>("Consulta excluído com sucesso.", HttpStatus.OK);
        }
        return new ResponseEntity<>("Erro ao excluir consulta.", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}