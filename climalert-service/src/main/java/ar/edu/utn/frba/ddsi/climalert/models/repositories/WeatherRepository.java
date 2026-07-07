package ar.edu.utn.frba.ddsi.climalert.models.repositories;

import ar.edu.utn.frba.ddsi.climalert.models.entities.WeatherData;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class WeatherRepository {
    // Lista segura para subprocesos concurrentes (los schedulers corren en paralelo)
    private final List<WeatherData> historial = new CopyOnWriteArrayList<>();

    // Guarda el clima en el histórico local
    public void save(WeatherData datos) {
        historial.add(datos);
    }

    // Devuelve el último registro climático almacenado
    public Optional<WeatherData> findLatest() {
        if (historial.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(historial.get(historial.size() - 1));
    }
}