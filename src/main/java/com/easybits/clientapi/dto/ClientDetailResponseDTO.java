package com.easybits.clientapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Detailed client representation including all associated addresses")
public class ClientDetailResponseDTO extends ClientResponseDTO {

    public ClientDetailResponseDTO(UUID id, String name, String taxId, String phone, String email,
                                   Boolean hasWhatsapp, LocalDateTime createdAt, LocalDateTime updatedAt,
                                   List<AddressResponseDTO> addresses) {
        super(id, name, taxId, phone, email, hasWhatsapp, createdAt, updatedAt, addresses);
    }
}
