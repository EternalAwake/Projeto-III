package com.senai.ProjetoAplicadoIII.services;

import com.senai.ProjetoAplicadoIII.dto.UsuarioDto;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import com.senai.ProjetoAplicadoIII.repositories.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired UsuarioRepository usuarioRepository;

    public UsuarioModel autenticar(String usuarioEmail, String senha) {

        Optional<UsuarioModel> usuarioOpt = usuarioRepository.findByUsuarioEmail(usuarioEmail);

        if (usuarioOpt.isEmpty()) {
            return null;
        }

        UsuarioModel usuario = usuarioOpt.get();

        if (Objects.equals(senha, usuario.getUsuarioSenha())) {
            usuario.setUsuarioNome(usuario.getUsuarioNome());
            usuario.setUsuarioEmail(usuario.getUsuarioEmail());
            usuario.setUsuarioSenha(usuario.getUsuarioSenha());
            usuario.setUsuarioPapel(usuario.getUsuarioPapel());
            usuario.setDataCriacao(usuario.getDataCriacao());
            usuario.setAtivo(usuario.isAtivo());
            usuario.setUltimoAcesso(LocalDateTime.now());
            usuarioRepository.save(usuario);
            return usuario;
        } else {
            return null;
        }
    }

    @Transactional
    public String cadastrarUsuario(UsuarioDto usuarioDto) {

        UsuarioModel usuarioModel = new UsuarioModel();
        Optional<UsuarioModel> usuarioModelOptional = usuarioRepository.findByUsuarioEmail(usuarioDto.getUsuarioEmail());

        if(usuarioModelOptional.isPresent()) {
            System.out.println(1);
            return "Erro: O email '" + usuarioDto.getUsuarioNome() + "' já está em uso!";
        }else {
            usuarioModel.setUsuarioNome(usuarioDto.getUsuarioNome());
            usuarioModel.setUsuarioSenha(usuarioDto.getUsuarioSenha());
            usuarioModel.setUsuarioPapel(usuarioDto.getUsuarioPapel());
            usuarioModel.setDataCriacao(LocalDateTime.now());
            usuarioModel.setAtivo(true);
            usuarioModel.setUsuarioEmail(usuarioDto.getUsuarioEmail());
            if(usuarioModel.getUsuarioPapel().isEmpty()) {
                usuarioModel.setUsuarioPapel("Medico");
            }
            usuarioRepository.save(usuarioModel);
            return null;
        }
    }

    public UsuarioDto buscarUsuario(Long id) {
        Optional<UsuarioModel> usuarioModelOptional = usuarioRepository.findById(id);
        UsuarioDto usuarioDto = new UsuarioDto();
        if(usuarioModelOptional.isPresent()) {
            usuarioDto.setUsuarioId(usuarioModelOptional.get().getUsuarioId());
            usuarioDto.setUsuarioNome(usuarioModelOptional.get().getUsuarioNome());
            usuarioDto.setUsuarioPapel(usuarioModelOptional.get().getUsuarioPapel());
            usuarioDto.setUsuarioSenha(usuarioModelOptional.get().getUsuarioSenha());
            usuarioDto.setUsuarioEmail(usuarioModelOptional.get().getUsuarioEmail());
            usuarioDto.setAtivo(usuarioModelOptional.get().isAtivo());
            usuarioDto.setDataCriacao(usuarioModelOptional.get().getDataCriacao());
            usuarioDto.setUltimoAcesso(usuarioModelOptional.get().getUltimoAcesso());
        }
        return usuarioDto;
    }

    public List<UsuarioDto> obterMedicos() {
        List<UsuarioModel> usuarioModelList = usuarioRepository.findByUsuarioPapel("Medico");
        List<UsuarioDto> usuarioDtoList = new ArrayList<>();
        for(UsuarioModel usuarioModel : usuarioModelList) {
            UsuarioDto usuarioDto = new UsuarioDto();
            usuarioDto.setUsuarioId(usuarioModel.getUsuarioId());
            usuarioDto.setUsuarioNome(usuarioModel.getUsuarioNome());
            usuarioDto.setUsuarioPapel(usuarioModel.getUsuarioPapel());
            usuarioDto.setUsuarioSenha(usuarioModel.getUsuarioSenha());
            usuarioDto.setUsuarioEmail(usuarioModel.getUsuarioEmail());
            usuarioDto.setUltimoAcesso(usuarioModel.getUltimoAcesso());
            usuarioDto.setDataCriacao(usuarioModel.getDataCriacao());
            usuarioDtoList.add(usuarioDto);
        }
        return usuarioDtoList;
    }

    public List<UsuarioDto> obterSecretarios() {
        List<UsuarioModel> usuarioModelList = usuarioRepository.findByUsuarioPapel("Secretario");
        List<UsuarioDto> usuarioDtoList = new ArrayList<>();
        for(UsuarioModel usuarioModel : usuarioModelList) {
            UsuarioDto usuarioDto = new UsuarioDto();
            usuarioDto.setUsuarioId(usuarioModel.getUsuarioId());
            usuarioDto.setUsuarioNome(usuarioModel.getUsuarioNome());
            usuarioDto.setUsuarioPapel(usuarioModel.getUsuarioPapel());
            usuarioDto.setUsuarioSenha(usuarioModel.getUsuarioSenha());
            usuarioDto.setUsuarioEmail(usuarioModel.getUsuarioEmail());
            usuarioDto.setUltimoAcesso(usuarioModel.getUltimoAcesso());
            usuarioDto.setDataCriacao(usuarioModel.getDataCriacao());
            usuarioDtoList.add(usuarioDto);
        }
        return usuarioDtoList;
    }

    @Transactional
    public String alterarMedico(UsuarioDto usuarioDto) {
        Optional<UsuarioModel> usuarioModelOptional = usuarioRepository.findById(usuarioDto.getUsuarioId());
        usuarioModelOptional.get().setUsuarioId(usuarioDto.getUsuarioId());
        usuarioModelOptional.get().setUsuarioNome(usuarioDto.getUsuarioNome());
        usuarioModelOptional.get().setUsuarioPapel(usuarioDto.getUsuarioPapel());
        usuarioModelOptional.get().setUsuarioSenha(usuarioDto.getUsuarioSenha());
        usuarioRepository.save(usuarioModelOptional.get());
        return null;
    }

    @Transactional
    public boolean excluirMedico(Long id) {
        usuarioRepository.deleteById(id);
        return true;
    }

    @Transactional
    public boolean excluirSecretario(Long id) {
        usuarioRepository.deleteById(id);
        return true;
    }

    @Transactional
    public void salvarUsuario(UsuarioModel usuario) {
        usuarioRepository.save(usuario);
    }

}
