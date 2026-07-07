package ar.edu.utn.frba.ddsi.climalert.schedulers;



import ar.edu.utn.frba.ddsi.climalert.models.entities.WeatherData;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.WeatherRepository;
import ar.edu.utn.frba.ddsi.climalert.services.NotificacionService;
import ar.edu.utn.frba.ddsi.climalert.services.WeatherClientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherScheduler {

    @Autowired
    private WeatherClientService weatherClientService;

    @Autowired
    private WeatherRepository weatherRepository;

    @Autowired
    private NotificacionService notificationService;

    // Requerimiento 1: Cada 5 minutos (300000 ms) obtiene datos y almacena
    @Scheduled(fixedRate = 300000)
    public void runFetchWeather() {
        System.out.println("[Scheduler] Iniciando consulta programada a WeatherAPI...");
        WeatherData datos = weatherClientService.fetchCurrentWeather();
        if (datos != null) {
            weatherRepository.save(datos);
            System.out.println("[Scheduler] Datos climáticos guardados en el histórico local.");
        }
    }

    // Requerimiento 2 y 3: Cada 1 minuto (60000 ms) analiza el último registro disponible
    @Scheduled(fixedRate = 60000)
    public void runProcessAlerts() {
        System.out.println("[Scheduler] Analizando condiciones críticas...");

        weatherRepository.findLatest().ifPresent(ultimoClima -> {
            // Regla fijada: temperatura > 35° y humedad > 60%
            if (ultimoClima.getTemperatura() > 35.0 && ultimoClima.getHumedad() > 60.0) {
                System.out.println("[CRÍTICO] ¡Condición de peligro detectada! Disparando emails...");
                notificationService.sendAlert(ultimoClima);
            }
        });
    }
}
