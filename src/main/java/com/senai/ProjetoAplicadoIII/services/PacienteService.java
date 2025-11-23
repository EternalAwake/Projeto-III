package com.senai.ProjetoAplicadoIII.services;

import com.senai.ProjetoAplicadoIII.dto.PacienteDto;
import com.senai.ProjetoAplicadoIII.models.PacienteModel;
import com.senai.ProjetoAplicadoIII.repositories.PacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<PacienteDto> buscarPacientes() {
        List<PacienteModel> pacientesModel = pacienteRepository.findAll();

        List<PacienteDto> pacientesDto = new ArrayList<>();

        for(PacienteModel pacienteModel : pacientesModel) {

            PacienteDto pacienteDto = new PacienteDto();

            pacienteDto.setPacienteId(pacienteModel.getPacienteId());
            pacienteDto.setPacienteNome(pacienteModel.getPacienteNome());
            pacienteDto.setPacienteCPF(pacienteModel.getPacienteCPF());
            pacienteDto.setPacienteTelefone(pacienteModel.getPacienteTelefone());
            pacienteDto.setPacienteDataNasc(pacienteModel.getPacienteDataNasc());
            pacienteDto.setPacienteEmail(pacienteModel.getPacienteEmail());

            pacienteDto.setPacienteRG(pacienteModel.getPacienteRG());
            pacienteDto.setPacienteRua(pacienteModel.getPacienteRua());
            pacienteDto.setPacienteNumero(pacienteModel.getPacienteNumero());
            pacienteDto.setPacienteBairro(pacienteModel.getPacienteBairro());
            pacienteDto.setPacienteCidade(pacienteModel.getPacienteCidade());
            pacienteDto.setPacienteCEP(pacienteModel.getPacienteCEP());

            pacienteDto.setDataCadastro(pacienteModel.getDataCadastro());

            pacientesDto.add(pacienteDto);
        }

        return pacientesDto;
    }

    @Transactional
    public String cadastrarPaciente(PacienteDto pacienteDto) {

        Optional<PacienteModel> optionalPacienteModel = pacienteRepository.findByPacienteCPF(pacienteDto.getPacienteCPF());

        if(!optionalPacienteModel.isPresent()) {
            PacienteModel pacienteModel = new PacienteModel();
            pacienteModel.setPacienteCPF(pacienteDto.getPacienteCPF());
            pacienteModel.setPacienteNome(pacienteDto.getPacienteNome());
            pacienteModel.setPacienteTelefone(pacienteDto.getPacienteTelefone());
            pacienteModel.setPacienteDataNasc(pacienteDto.getPacienteDataNasc());
            pacienteModel.setPacienteEmail(pacienteDto.getPacienteEmail());
            pacienteModel.setPacienteRG(pacienteDto.getPacienteRG());
            pacienteModel.setPacienteRua(pacienteDto.getPacienteRua());
            pacienteModel.setPacienteNumero(pacienteDto.getPacienteNumero());
            pacienteModel.setPacienteBairro(pacienteDto.getPacienteBairro());
            pacienteModel.setPacienteCidadeEstado(pacienteDto.getPacienteCidade());
            pacienteModel.setPacienteCEP(pacienteDto.getPacienteCEP());

            pacienteModel.setDataCadastro(LocalDateTime.now());

            pacienteRepository.save(pacienteModel);
            return null;
        }
        return "Erro: O CPF informado '" + pacienteDto.getPacienteCPF() + "' já está em uso.";
    }

    public PacienteDto buscarPaciente(Long id) {
        Optional<PacienteModel> pacienteModelOptional = pacienteRepository.findById(id);
        PacienteDto pacienteDto = new PacienteDto();
        if(pacienteModelOptional.isPresent()) {
            pacienteDto.setPacienteId(pacienteModelOptional.get().getPacienteId());
            pacienteDto.setPacienteCPF(pacienteModelOptional.get().getPacienteCPF());
            pacienteDto.setPacienteNome(pacienteModelOptional.get().getPacienteNome());
            pacienteDto.setPacienteTelefone(pacienteModelOptional.get().getPacienteTelefone());
            pacienteDto.setPacienteDataNasc(pacienteModelOptional.get().getPacienteDataNasc());
            pacienteDto.setPacienteEmail(pacienteModelOptional.get().getPacienteEmail());
            pacienteDto.setPacienteRG(pacienteModelOptional.get().getPacienteRG());
            pacienteDto.setPacienteRua(pacienteModelOptional.get().getPacienteRua());
            pacienteDto.setPacienteNumero(pacienteModelOptional.get().getPacienteNumero());
            pacienteDto.setPacienteBairro(pacienteModelOptional.get().getPacienteBairro());
            pacienteDto.setPacienteCidade(pacienteModelOptional.get().getPacienteCidade());
            pacienteDto.setPacienteCEP(pacienteModelOptional.get().getPacienteCEP());
            pacienteDto.setDataCadastro(pacienteModelOptional.get().getDataCadastro());
        }
        return pacienteDto;
    }

    @Transactional
    public String alterarPaciente(PacienteDto pacienteDto) {

        Optional<PacienteModel> optionalPacienteModel = pacienteRepository.findById(pacienteDto.getPacienteId());
        optionalPacienteModel.get().setPacienteId(pacienteDto.getPacienteId());
        optionalPacienteModel.get().setPacienteTelefone(pacienteDto.getPacienteTelefone());
        optionalPacienteModel.get().setPacienteCPF(pacienteDto.getPacienteCPF());
        optionalPacienteModel.get().setPacienteTelefone(pacienteDto.getPacienteTelefone());
        optionalPacienteModel.get().setPacienteDataNasc(pacienteDto.getPacienteDataNasc());

        optionalPacienteModel.get().setPacienteRG(pacienteDto.getPacienteRG());
        optionalPacienteModel.get().setPacienteRua(pacienteDto.getPacienteRua());
        optionalPacienteModel.get().setPacienteNumero(pacienteDto.getPacienteNumero());
        optionalPacienteModel.get().setPacienteBairro(pacienteDto.getPacienteBairro());
        optionalPacienteModel.get().setPacienteCidadeEstado(pacienteDto.getPacienteCidade());
        optionalPacienteModel.get().setPacienteCEP(pacienteDto.getPacienteCEP());

        Optional<PacienteModel> pacienteExistente = pacienteRepository.findByPacienteCPF(optionalPacienteModel.get().getPacienteCPF());

        if(pacienteExistente.isPresent()) {
            return "Erro: O CPF informado '" + pacienteDto.getPacienteCPF() + "' já está em uso.";
        }else{
            pacienteRepository.save(optionalPacienteModel.get());
            return null;
        }
    }

    @Transactional
    public boolean excluirPaciente(Long id) {
        pacienteRepository.deleteById(id);
        return true;
    }

}