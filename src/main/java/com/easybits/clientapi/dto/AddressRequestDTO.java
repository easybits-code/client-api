package com.easybits.clientapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Payload for creating or updating an address")
public class AddressRequestDTO {

    @Schema(description = "Client UUID to which this address belongs (required when creating via /api/v1/addresses)", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    private UUID clientId;

    @Schema(description = "Street address and number", example = "Av. Paulista, 1000, Apt 101")
    @NotBlank(message = "Address is required")
    @Size(min = 2, max = 255, message = "Address must be between 2 and 255 characters")
    private String address;

    @Schema(description = "Brazilian postal code (CEP - numeric string with max 8 digits)", example = "01310100")
    @NotBlank(message = "CEP is required")
    @Pattern(regexp = "^\\d{1,8}$", message = "CEP must be a numeric string with at most 8 digits")
    private String cep;

    @Schema(description = "City name", example = "São Paulo")
    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    private String city;

    @Schema(description = "State abbreviation or name", example = "SP")
    @NotBlank(message = "State is required")
    @Size(min = 2, max = 50, message = "State must be between 2 and 50 characters")
    private String state;
}
