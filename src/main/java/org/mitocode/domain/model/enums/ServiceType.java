package org.mitocode.domain.model.enums;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ServiceType {

    @JsonProperty("standard")
    STANDARD("Envío Estándar"),  // Label, Multiplicador Costo, Horas SLA

    @JsonProperty("express")
    EXPRESS("Envío Rápido"),

    @JsonProperty("same_day")
    SAME_DAY("Mismo Día");

    private final  String description;

}
