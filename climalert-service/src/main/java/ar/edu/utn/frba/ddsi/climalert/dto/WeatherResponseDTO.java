package ar.edu.utn.frba.ddsi.climalert.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherResponseDTO(
        @JsonProperty("current") Actual actual
) {
}
