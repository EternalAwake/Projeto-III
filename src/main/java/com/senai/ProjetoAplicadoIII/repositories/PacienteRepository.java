package com.senai.ProjetoAplicadoIII.repositories;

import com.senai.ProjetoAplicadoIII.models.PacienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteModel, Long> {

    public Optional<PacienteModel> findByPacienteCPF(String pacienteCpf);

}