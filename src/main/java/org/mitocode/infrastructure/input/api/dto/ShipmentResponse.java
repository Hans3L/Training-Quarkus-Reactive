package org.mitocode.infrastructure.input.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "ShipmentResponse", description = "Respuesta estándar paginadas o únicas")
@RegisterForReflection
public class ShipmentResponse<T> {

    @Schema(description = "Lista de elementos encontrados (usado en paginación)")
    private List<T> elements;

    @Schema(description = "Objeto de datos principal (usado en respuestas simples)")
    private T data;

    @Schema(description = "Código de estado HTTP o interno", example = "200")
    private Integer status;

    @Schema(description = "Número de página actual", example = "1")
    private Integer page;

    @Schema(description = "Cantidad de elementos por página", example = "10")
    private Integer elementsByPage;

    @Schema(description = "Total de registros disponibles en la base de datos", example = "150")
    private Integer totalElements;
}
