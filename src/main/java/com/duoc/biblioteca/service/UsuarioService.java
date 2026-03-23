package com.duoc.biblioteca.service;

import org.springframework.stereotype.Service;
import com.duoc.biblioteca.repository.UsuarioRepository;
import com.duoc.biblioteca.model.Usuario;
import java.util.*;

@Service

public class UsuarioService {
    private final UsuarioRepository UsuarioRepository;

    public UsuarioService(UsuarioRepository UsuarioRepository){
        this.UsuarioRepository = UsuarioRepository;
    }

    public Usuario guardarUsuario(Usuario usuario){
            return UsuarioRepository.save(usuario);
    } 

    public Optional<Usuario> obtenerPorId(Long id) {
        return UsuarioRepository.findById(id);
    }
    public List<Usuario> obtenerTodos() {
        return UsuarioRepository.findAll();
    }
    public Usuario actualizarUsuario(Long id, Usuario detalleUsuario){
        Optional<Usuario> usuarioExiste = UsuarioRepository.findById(id);

        if (usuarioExiste.isPresent()){
            Usuario usuarioActualizar = usuarioExiste.get();
            usuarioActualizar.setRut(detalleUsuario.getRut());
            usuarioActualizar.setNombreCompleto(detalleUsuario.getNombreCompleto());
            usuarioActualizar.setCorreo(detalleUsuario.getCorreo());
            return UsuarioRepository.save(usuarioActualizar);
        } else {
            return null;
        }
    }
    public Boolean eliminarUsuario(Long id){
        if (UsuarioRepository.existsById(id)){
            UsuarioRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
