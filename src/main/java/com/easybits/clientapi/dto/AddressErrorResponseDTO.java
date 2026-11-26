package com.easybits.clientapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standardized error response payload for address operations")
public class AddressErrorResponseDTO {

    @Schema(description = "Timestamp when the error occurred")
    private LocalDateTime timestamp;

    @Schema(description = "HTTP status code", example = "400")
    private int status;

    @Schema(description = "HTTP error description", example = "Bad Request")
    private String error;

    @Schema(description = "Detailed error message", example = "Validation error in submitted fields")
    private String message;

    @Schema(description = "Request URI path", example = "/api/v1/addresses")
    private String path;

    @Schema(description = "Correlation ID for distributed tracing", example = "8f14e45f-ea9a-4b2c-9d21-1234567890ab")
    private String correlationId;

    @Schema(description = "Field-level validation errors")
    private Map<String, String> fieldErrors;
}
