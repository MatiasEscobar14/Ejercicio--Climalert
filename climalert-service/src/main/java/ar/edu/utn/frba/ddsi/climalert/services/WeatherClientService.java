package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.dto.WeatherResponseDTO;
import ar.edu.utn.frba.ddsi.climalert.models.entities.WeatherData;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherClientService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String URL = "https://api.weatherapi.com/v1/current.json?key=467097da0a5e44e9b15192656260407&q=Buenos%20Aires";

    public WeatherData fetchCurrentWeather() {
        try {
            WeatherResponseDTO respuesta = restTemplate.getForObject(URL, WeatherResponseDTO.class);

            if (respuesta != null && respuesta.actual() != null) {
                double temperatura = respuesta.actual().temperaturaC();
                double humedad = respuesta.actual().humedad();

                String condicionTexto = "Desconocido";
                if (respuesta.actual().condicion() != null) {
                    condicionTexto = respuesta.actual().condicion().texto();
                }

                // Creamos y retornamos el objeto de nuestro modelo en español
                return new WeatherData(temperatura, humedad, condicionTexto);
            }
        } catch (Exception e) {
            System.err.println("Error al consultar el proveedor de clima: " + e.getMessage());
        }
        return null;
    }
}
