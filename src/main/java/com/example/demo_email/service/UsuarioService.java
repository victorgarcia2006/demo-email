package com.example.demo_email.service;

import com.example.demo_email.model.Usuario;
import com.example.demo_email.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repo;

    public void registrar(Usuario usuario){
        if(repo.existsByEmail(usuario.getEmail())){
            throw new IllegalArgumentException("El correo ya está registrado");
        }
        repo.save(usuario);
    }

    public Usuario buscarPorEmail(String email){
        return repo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("No existe una cuenta con ese correo"));
    }
}
