package com.example.demo_email.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Async
    public void enviarHtml(String destinatario, String asunto, String plantilla, Map<String, Object> vars){
        log.info("Conectando con usuario {}", System.getenv("MAIL_USER"));
        try {
            Context ctx = new Context();
            ctx.setVariables(vars);
            String html = templateEngine.process("email/" + plantilla, ctx);

            MimeMessage mime = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mime, true, "UTF-8");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(html, true);

            mailSender.send(mime);
            log.info("Correo enviado a {}", destinatario);

        } catch (MessagingException e){
            log.error("Error enviando correo a {}: {}", destinatario, e.getMessage());
        }
    }
}
