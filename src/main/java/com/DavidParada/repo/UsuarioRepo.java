package com.DavidParada.repo;

import com.DavidParada.controller.IUsuarioController;
import com.DavidParada.model.dto.UsuarioDTO;
import com.DavidParada.model.entity.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepo implements IUsuarioRepo {
    private static final List<Usuario> USUARIOS = new ArrayList<Usuario>();
    private static Long NEXT_ID = 1L;

    @Override
    public Optional<Usuario> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public Usuario save(String email, String password, Optional<Long> id) {
        return null;
    }

    @Override
    public void deleteById(Long id) {
    }

    @Override
    public List<Usuario> findAll() {
        return List.of();
    }
}
