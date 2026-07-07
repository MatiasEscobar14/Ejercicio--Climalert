package ar.edu.utn.frba.ddsi.climalert.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Actual(
        @JsonProperty("temp_c") double temperaturaC,
        @JsonProperty("humidity") double humedad,
        @JsonProperty("condition") Condicion condicion
) {
}
