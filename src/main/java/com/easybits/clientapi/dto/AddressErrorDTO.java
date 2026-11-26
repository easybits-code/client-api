package com.easybits.clientapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standardized error response payload for address operations")
public class AddressErrorDTO extends AddressErrorResponseDTO {

    public AddressErrorDTO(LocalDateTime timestamp, int status, String error, String message, String path, String correlationId, Map<String, String> fieldErrors) {
        super(timestamp, status, error, message, path, correlationId, fieldErrors);
    }
}
