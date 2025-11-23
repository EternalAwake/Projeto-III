package com.senai.ProjetoAplicadoIII.services;

import com.senai.ProjetoAplicadoIII.StatusConsulta;
import com.senai.ProjetoAplicadoIII.dto.ConsultaDto;
import com.senai.ProjetoAplicadoIII.dto.DashboardDto;
import com.senai.ProjetoAplicadoIII.models.ConsultaModel;
import com.senai.ProjetoAplicadoIII.models.PacienteModel;
import com.senai.ProjetoAplicadoIII.repositories.ConsultaRepository;
import com.senai.ProjetoAplicadoIII.repositories.PacienteRepository;
import jakarta.transaction.Status;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<ConsultaDto> buscarConsultas() {

        List<ConsultaModel> consultaModelList = consultaRepository.findAll();

        List<ConsultaDto> consultaDtoList = new ArrayList<>();

        for(ConsultaModel consultaModel : consultaModelList) {

            ConsultaDto consultaDto = new ConsultaDto();

            consultaDto.setConsultaId(consultaModel.getConsultaId());
            consultaDto.setConsultaHora(consultaModel.getConsultaHora());
            consultaDto.setConsultaData(consultaModel.getConsultaData());
            consultaDto.setConsultaObservacoes(consultaModel.getConsultaObservacoes());
            consultaDto.setPacienteId(consultaModel.getPacienteId());
            consultaDto.setStatus(consultaModel.getStatus());
            consultaDto.setRegistroClinico(consultaModel.getRegistroClinico());

            consultaDtoList.add(consultaDto);
        }
        return consultaDtoList;

    }

    public List<ConsultaDto> buscarConsultasPorMedico(long medicoId) {

        List<ConsultaModel> consultaModelList = consultaRepository.findByUsuarioId_UsuarioId(medicoId);

        List<ConsultaDto> consultaDtoList = new ArrayList<>();

        for(ConsultaModel consultaModel : consultaModelList) {

            ConsultaDto consultaDto = new ConsultaDto();

            consultaDto.setConsultaId(consultaModel.getConsultaId());
            consultaDto.setConsultaHora(consultaModel.getConsultaHora());
            consultaDto.setConsultaData(consultaModel.getConsultaData());
            consultaDto.setConsultaObservacoes(consultaModel.getConsultaObservacoes());
            consultaDto.setPacienteId(consultaModel.getPacienteId());
            consultaDto.setStatus(consultaModel.getStatus());
            consultaDto.setRegistroClinico(consultaModel.getRegistroClinico());

            consultaDtoList.add(consultaDto);
        }

        return consultaDtoList;
    }

    @Transactional
    public String cadastrarConsulta(ConsultaDto consultaDto) {

        // Você ainda precisa do PacienteModel para salvar a consulta no final!
        PacienteModel pacienteSelecionado = pacienteRepository.findById(consultaDto.getPacienteId().getPacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado!"));

        String cpfParaValidacao = pacienteSelecionado.getPacienteCPF(); // Obtém o CPF

        Optional<ConsultaModel> consultaExistente = consultaRepository.findByPacienteId_PacienteCPFAndConsultaDataAndConsultaHora(
                cpfParaValidacao,
                consultaDto.getConsultaData(),
                consultaDto.getConsultaHora()
        );

        if (consultaExistente.isPresent()) {
            return "Erro: O paciente " + pacienteSelecionado.getPacienteNome() + " já possui consulta marcada nesse dia e horário!";
        }

        ConsultaModel novaConsulta = new ConsultaModel();

        novaConsulta.setPacienteId(pacienteSelecionado);
        novaConsulta.setConsultaData(consultaDto.getConsultaData());
        novaConsulta.setConsultaHora(consultaDto.getConsultaHora());
        novaConsulta.setConsultaObservacoes(consultaDto.getConsultaObservacoes());
        novaConsulta.setStatus(StatusConsulta.AGENDADA);
        novaConsulta.setUsuarioId(consultaDto.getUsuarioId());

        consultaRepository.save(novaConsulta);

        return null;
    }

    public ConsultaDto buscarConsulta(Long id) {
        Optional<ConsultaModel> consultaModelOptional = consultaRepository.findById(id);
        ConsultaDto consultaDto = new ConsultaDto();
        if(consultaModelOptional.isPresent()) {
            consultaDto.setConsultaId(consultaModelOptional.get().getConsultaId());
            consultaDto.setConsultaData(consultaModelOptional.get().getConsultaData());
            System.out.println(consultaDto.getConsultaData());
            consultaDto.setConsultaHora(consultaModelOptional.get().getConsultaHora());
            consultaDto.setConsultaObservacoes(consultaModelOptional.get().getConsultaObservacoes());
            consultaDto.setPacienteId(consultaModelOptional.get().getPacienteId());
            consultaDto.setUsuarioId(consultaModelOptional.get().getUsuarioId());
            consultaDto.setStatus(consultaModelOptional.get().getStatus());
            consultaDto.setRegistroClinico(consultaModelOptional.get().getRegistroClinico());
        }
        return consultaDto;
    }

    @Transactional
    public String alterarConsulta(ConsultaDto consultaDto) {

        Optional<ConsultaModel> optionalConsultaModel = consultaRepository.findById(consultaDto.getConsultaId());
        optionalConsultaModel.get().setConsultaId(consultaDto.getConsultaId());
        optionalConsultaModel.get().setConsultaData(consultaDto.getConsultaData());
        optionalConsultaModel.get().setConsultaHora(consultaDto.getConsultaHora());
        optionalConsultaModel.get().setConsultaObservacoes(consultaDto.getConsultaObservacoes());
        optionalConsultaModel.get().setPacienteId(consultaDto.getPacienteId());
        optionalConsultaModel.get().setUsuarioId(consultaDto.getUsuarioId());
        optionalConsultaModel.get().setRegistroClinico(consultaDto.getRegistroClinico());
        optionalConsultaModel.get().setStatus(consultaDto.getStatus());

        consultaRepository.save(optionalConsultaModel.get());
        return null;

        }


    @Transactional
    public boolean excluirConsulta(Long id) {
        consultaRepository.deleteById(id);
        return true;
    }

    public DashboardDto buscarEstatisticasDoDia(Long medicoId) {
        LocalDate hoje = LocalDate.now();

        System.out.println(medicoId);
        System.out.println(hoje);

        // 1. Total de consultas para o médico hoje
        long total = consultaRepository.countByUsuarioId_UsuarioIdAndConsultaData(medicoId, hoje);

        // 2. Consultas pendentes (Ex: AGENDADA, CONFIRMADA, EM_ATENDIMENTO)
        List<StatusConsulta> pendentes = List.of(
                StatusConsulta.AGENDADA,
                StatusConsulta.EM_ATENDIMENTO
        );
        long pendentesCount = consultaRepository.countByUsuarioId_UsuarioIdAndConsultaDataAndStatusIn(medicoId, hoje, pendentes);

        // 3. Consultas concluídas (Ex: CONCLUIDA)
        long concluidasCount = consultaRepository.countByUsuarioId_UsuarioIdAndConsultaDataAndStatus(
                medicoId,
                hoje,
                StatusConsulta.CONCLUIDA
        );

        return new DashboardDto(total, pendentesCount, concluidasCount);
    }

    public List<ConsultaDto> buscarConsultasDoDia(Long medicoId) {
        LocalDate hoje = LocalDate.now();
        List<ConsultaModel> consultas = consultaRepository.findByUsuarioId_UsuarioIdAndConsultaDataOrderByConsultaHoraAsc(
                medicoId,
                hoje
        );
        List<ConsultaDto> consultaDtoList = new ArrayList<>();
        for(ConsultaModel consultaModel : consultas) {

            ConsultaDto consultaDto = new ConsultaDto();

            consultaDto.setConsultaId(consultaModel.getConsultaId());
            consultaDto.setConsultaHora(consultaModel.getConsultaHora());
            consultaDto.setConsultaData(consultaModel.getConsultaData());
            consultaDto.setConsultaObservacoes(consultaModel.getConsultaObservacoes());
            consultaDto.setPacienteId(consultaModel.getPacienteId());
            consultaDto.setStatus(consultaModel.getStatus());
            consultaDto.setRegistroClinico(consultaModel.getRegistroClinico());

            consultaDtoList.add(consultaDto);
        }
        return consultaDtoList;
    }

    public String registrarConsulta(ConsultaDto consultaDto) {

        Optional<ConsultaModel> optionalConsultaModel = consultaRepository.findById(consultaDto.getConsultaId());
        if (optionalConsultaModel == null) {
            // Se a entidade não foi encontrada, retorne a mensagem de erro.
            return "Erro: A consulta de ID " + consultaDto.getConsultaId() + " não existe para registro.";
        }

        if(consultaDto.getRegistroClinico().isEmpty()) {
            return "Registro clínico é obrigatório!";
        }else{
            optionalConsultaModel.get().setRegistroClinico(consultaDto.getRegistroClinico());
            optionalConsultaModel.get().setStatus(consultaDto.getStatus());
            consultaRepository.save(optionalConsultaModel.get());
            return null;
        }

    }

}