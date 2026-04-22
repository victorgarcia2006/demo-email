package com.example.demo_email.controller;

import com.example.demo_email.model.Usuario;
import com.example.demo_email.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String logout,
                        Model model) {
        if(error != null) model.addAttribute("error", "Correo o contraseña incorrectos");
        if(logout != null) model.addAttribute("logout", "Sesion cerrada");
        return "login";
    }

    @GetMapping("/registro")
    public String registroForm(Model model){
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@ModelAttribute Usuario usuario,
                            RedirectAttributes flash){
        try{
            usuarioService.registrar(usuario);
            flash.addFlashAttribute("exito", "Cuenta creada. Ya puedes iniciar sesión.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/registro";
        }
    }

    @GetMapping("/home")
    public String home(){
        return "home";
    }
}
