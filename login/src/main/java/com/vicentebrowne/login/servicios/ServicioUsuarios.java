package com.vicentebrowne.login.servicios;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vicentebrowne.login.modelos.Usuario;
import com.vicentebrowne.login.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {

    @Autowired
    private RepositorioUsuarios repoU;

    public ServicioUsuarios(RepositorioUsuarios repoU){
        this.repoU = repoU;
    }

    public Usuario agregarUsuario(Usuario nuevoUsuario){
        String hashed = BCrypt.hashpw(nuevoUsuario.getContrasenia(), BCrypt.gensalt());
        nuevoUsuario.setContrasenia(hashed);
        nuevoUsuario.setConfirmacionContrasenia(null); 
        return this.repoU.save(nuevoUsuario);
    }

    public Usuario obtenerPorCorreoYContrasenia(String correo, String contrasenia){
        Usuario usuario = this.repoU.findByCorreo(correo);
        if(usuario == null){
            return null;
        }
        if(BCrypt.checkpw(contrasenia, usuario.getContrasenia())){
            return usuario;
        }
        return null;
    }
}

