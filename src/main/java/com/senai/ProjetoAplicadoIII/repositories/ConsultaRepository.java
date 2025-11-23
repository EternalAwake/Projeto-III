package com.senai.ProjetoAplicadoIII.repositories;

import com.senai.ProjetoAplicadoIII.StatusConsulta;
import com.senai.ProjetoAplicadoIII.models.ConsultaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultaRepository extends JpaRepository<ConsultaModel, Long> {

    Optional<ConsultaModel> findByPacienteId_PacienteCPFAndConsultaDataAndConsultaHora(
            String pacienteCPF,
            LocalDate consultaData,
            LocalTime consultaHora
    );

    List<ConsultaModel> findByUsuarioId_UsuarioId(long medicoId);

    // 1. Total de consultas de um médico em uma data específica
    long countByUsuarioId_UsuarioIdAndConsultaData(Long usuarioId, LocalDate consultaData);

    // 2. Contar consultas com status específico
    long countByUsuarioId_UsuarioIdAndConsultaDataAndStatus(Long usuarioId, LocalDate consultaData, StatusConsulta status);

    // 3. Contar consultas com status dentro de uma lista (O método que gerou o erro original)
    long countByUsuarioId_UsuarioIdAndConsultaDataAndStatusIn(Long usuarioId, LocalDate consultaData, List<StatusConsulta> status);

    // 4. Buscar a lista de consultas do dia
    List<ConsultaModel> findByUsuarioId_UsuarioIdAndConsultaDataOrderByConsultaHoraAsc(Long usuarioId, LocalDate consultaData);

}