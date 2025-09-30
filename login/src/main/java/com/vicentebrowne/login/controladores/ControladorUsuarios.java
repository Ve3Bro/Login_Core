package com.vicentebrowne.login.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.vicentebrowne.login.modelos.LoginUsuario;
import com.vicentebrowne.login.modelos.Usuario;
import com.vicentebrowne.login.servicios.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ControladorUsuarios {

    @Autowired
    private ServicioUsuarios servU;

    // Mostrar formulario de registro/login
    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("nuevoUsuario", new Usuario());
        model.addAttribute("loginUsuario", new LoginUsuario());
        return "index";
    }

    // Registro de usuario
    @PostMapping("/procesa/registro")
    public String agregarUsuario(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
                                 BindingResult validaciones,
                                 Model model) {
        // Validar que contraseñas coincidan
        if(!nuevoUsuario.getContrasenia().equals(nuevoUsuario.getConfirmacionContrasenia())){
            validaciones.rejectValue("confirmacionContrasenia", "contraseniaNoCoinciden", "Las contraseñas no coinciden");
        }

        // Si hay errores, regresar al formulario
        if(validaciones.hasErrors()){
            model.addAttribute("loginUsuario", new LoginUsuario());
            return "index";
        }

        this.servU.agregarUsuario(nuevoUsuario);
        return "redirect:/inicio";
    }

    // Login de usuario
    @PostMapping("/procesa/login")
    public String procesarLogin(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
                                BindingResult validaciones,
                                HttpSession session,
                                Model model) {

        Usuario validarLogin = this.servU.obtenerPorCorreoYContrasenia(
            loginUsuario.getCorreo(), loginUsuario.getContrasenia()
        );

        if(validarLogin == null){
            validaciones.rejectValue("contrasenia", "credencialesIncorrectas", "Credenciales Incorrectas");
        }

        if(validaciones.hasErrors()){
            model.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }

        // Guardar usuario en sesión
        session.setAttribute("usuarioLogueado", validarLogin);
        return "redirect:/inicio";
    }

    // Página de inicio, solo accesible si hay sesión
    @GetMapping("/inicio")
    public String mostrarInicio(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");
        if(usuario == null) {
            // No hay sesión, volver al login
            model.addAttribute("nuevoUsuario", new Usuario());
            model.addAttribute("loginUsuario", new LoginUsuario());
            return "index";
        }
        return "inicio";
    }

    // Logout seguro
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session, Model model) {
        session.invalidate();
        model.addAttribute("nuevoUsuario", new Usuario());
        model.addAttribute("loginUsuario", new LoginUsuario());
        return "index";
    }
}




