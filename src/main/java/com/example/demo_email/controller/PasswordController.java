package com.example.demo_email.controller;

import com.example.demo_email.model.Usuario;
import com.example.demo_email.service.EmailService;
import com.example.demo_email.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Map;

@Controller
@RequestMapping("/recuperar-password")
@RequiredArgsConstructor
public class PasswordController {

    private final UsuarioService usuarioService;
    private final EmailService emailService;

    @GetMapping
    public String formulario(){
        return "recuperar-password";
    }

    @PostMapping
    public String enviarPassword(@RequestParam String email,
                                 RedirectAttributes flash) {
        try{
            Usuario usuario = usuarioService.buscarPorEmail(email);

            emailService.enviarHtml(
                    usuario.getEmail(),
                    "Recuperación de contraseña",
                    "recuperar-password",
                    Map.of(
                            "nombre", usuario.getNombre(),
                            "password", usuario.getPassword(),
                            "email", usuario.getEmail()
                    )
            );

            flash.addFlashAttribute("exito", "Te enviamos la contraseña a " + email);
        } catch (IllegalArgumentException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/recuperar-password";
    }
}
