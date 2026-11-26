package com.easybits.clientapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Client representation returned by the API")
public class ClientResponseDTO {

    @Schema(description = "Unique client identifier (UUID)", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    private UUID id;

    @Schema(description = "Client full name", example = "John Doe")
    private String name;

    @Schema(description = "Normalized Brazilian individual taxpayer ID (CPF - 11 digits)", example = "52998224725")
    private String taxId;

    @Schema(description = "Client phone number", example = "+5511999998888")
    private String phone;

    @Schema(description = "Client email address", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Indicates whether the phone number is registered on WhatsApp", example = "true")
    private Boolean hasWhatsapp;

    @Schema(description = "Record creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Record last update timestamp")
    private LocalDateTime updatedAt;

    @Schema(description = "List of associated addresses")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<AddressResponseDTO> addresses;
}
