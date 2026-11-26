package com.easybits.clientapi.dto;

import com.easybits.clientapi.validation.ValidTaxId;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Payload for creating or updating a client")
public class ClientRequestDTO {

    @Schema(description = "Client full name", example = "John Doe")
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 150, message = "Name must be between 2 and 150 characters")
    private String name;

    @Schema(description = "Brazilian individual taxpayer ID (CPF - 11 digits, formatted or unformatted)", example = "52998224725")
    @NotBlank(message = "Tax ID is required")
    @ValidTaxId(message = "Invalid tax ID (CPF)")
    private String taxId;

    @Schema(description = "Client phone number with area code", example = "+5511999998888")
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^\\+?[0-9\\s()-]{8,20}$", message = "Invalid phone format")
    private String phone;

    @Schema(description = "Client email address", example = "john.doe@example.com")
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    private String email;

    @Schema(description = "Indicates whether the phone number is registered on WhatsApp", example = "true")
    @NotNull(message = "hasWhatsapp flag is required")
    private Boolean hasWhatsapp;
}
