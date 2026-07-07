package ar.edu.utn.frba.ddsi.climalert.models.entities;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor

public class WeatherData {
    private LocalDateTime fechaHora = LocalDateTime.now();
    private double temperatura;
    private double humedad;
    private String condicion;

    public WeatherData(double temperatura, double humedad, String condicion) {
        this.fechaHora = LocalDateTime.now();
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.condicion = condicion;
    }
}