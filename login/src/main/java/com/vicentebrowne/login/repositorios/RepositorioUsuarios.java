package com.vicentebrowne.login.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.vicentebrowne.login.modelos.Usuario;

@Repository
public interface RepositorioUsuarios extends CrudRepository<Usuario, Long>{
    
    Usuario save(Usuario nuevoUsuario);

    Usuario findByCorreo(String correo);
}
