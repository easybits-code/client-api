package com.easybits.clientapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Address representation returned by the API")
public class AddressResponseDTO {

    @Schema(description = "Unique address identifier (UUID)", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    private UUID id;

    @Schema(description = "Unique client identifier (UUID)", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    private UUID clientId;

    @Schema(description = "Street address and number", example = "Av. Paulista, 1000, Apt 101")
    private String address;

    @Schema(description = "Brazilian postal code (CEP - numeric string with max 8 digits)", example = "01310100")
    private String cep;

    @Schema(description = "City name", example = "São Paulo")
    private String city;

    @Schema(description = "State abbreviation or name", example = "SP")
    private String state;

    @Schema(description = "Record creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Record last update timestamp")
    private LocalDateTime updatedAt;
}
