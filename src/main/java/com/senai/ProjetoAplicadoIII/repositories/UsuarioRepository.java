package com.senai.ProjetoAplicadoIII.repositories;

import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {

    public Optional<UsuarioModel> findByUsuarioEmail(String usuarioEmail);

    public List<UsuarioModel> findByUsuarioPapel(String usuarioPapel);

    // Método corrigido - retorna Optional<UsuarioModel>
    @Query("SELECT u FROM UsuarioModel u WHERE u.usuarioEmail = :email AND u.usuarioId != :usuarioId")
    Optional<UsuarioModel> findByUsuarioEmailAndUsuarioIdNot(@Param("email") String email,
                                                             @Param("usuarioId") Long usuarioId);

}