package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.entities.WeatherData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificacionService {
    @Autowired
    private JavaMailSender mailSender;

    private final String[] destinatarios = {
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    };

    public void sendAlert(WeatherData datos) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(destinatarios);
            mensaje.setSubject("⚠️ ALERTA METEOROLÓGICA CRÍTICA ⚠️");
            mensaje.setText(String.format(
                    "Se han detectado condiciones climáticas peligrosas:\n\n" +
                            "Fecha y Hora: %s\n" +
                            "Temperatura: %.1f°C (Crítica > 35°C)\n" +
                            "Humedad: %.1f%% (Crítica > 60%%)\n" +
                            "Condición: %s\n\n" +
                            "Servicio de Monitoreo Autónomo Climalert.",
                    datos.getFechaHora(), datos.getTemperatura(), datos.getHumedad(), datos.getCondicion()
            ));

            mailSender.send(mensaje);
            System.out.println("[Email] Correos de alerta enviados correctamente a las 3 entidades.");
        } catch (Exception e) {
            System.err.println("[Email] Error al intentar enviar los correos: " + e.getMessage());
        }
    }
}
