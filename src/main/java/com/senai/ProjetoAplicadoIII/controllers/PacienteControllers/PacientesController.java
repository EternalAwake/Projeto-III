package com.senai.ProjetoAplicadoIII.controllers.PacienteControllers;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.services.PacienteService;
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
@RequestMapping("/pacientes")
public class PacientesController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping()
    public String exibirPacientes(HttpSession session, Model model) {

        //Sessão
        UsuarioModel usuario = (UsuarioModel) session.getAttribute("usuarioDto");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuarioDto", usuario);

        List<PacienteDto> listaPacientesDto = pacienteService.buscarPacientes();
        model.addAttribute("pacientes", listaPacientesDto);
        return "pacientes";
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluirPaciente(@PathVariable Long id) {

        boolean retorno = pacienteService.excluirPaciente(id);

        if(retorno) {
            return new ResponseEntity<>("Paciente excluído com sucesso.", HttpStatus.OK);
        }

        return new ResponseEntity<>("Erro ao excluir paciente.", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}