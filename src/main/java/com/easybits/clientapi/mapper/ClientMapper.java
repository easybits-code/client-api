package com.easybits.clientapi.mapper;

import com.easybits.clientapi.dto.AddressResponseDTO;
import com.easybits.clientapi.dto.ClientRequestDTO;
import com.easybits.clientapi.dto.ClientResponseDTO;
import com.easybits.clientapi.entity.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientMapper {

    private final AddressMapper addressMapper;

    public Client toEntity(ClientRequestDTO dto) {
        return Client.builder()
                .name(dto.getName().trim())
                .taxId(normalizeTaxId(dto.getTaxId()))
                .phone(dto.getPhone().trim())
                .email(dto.getEmail().trim().toLowerCase())
                .hasWhatsapp(dto.getHasWhatsapp())
                .build();
    }

    public void updateEntity(Client entity, ClientRequestDTO dto) {
        entity.setName(dto.getName().trim());
        entity.setTaxId(normalizeTaxId(dto.getTaxId()));
        entity.setPhone(dto.getPhone().trim());
        entity.setEmail(dto.getEmail().trim().toLowerCase());
        entity.setHasWhatsapp(dto.getHasWhatsapp());
    }

    public ClientResponseDTO toResponseDTO(Client entity) {
        return ClientResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .taxId(entity.getTaxId())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .hasWhatsapp(entity.getHasWhatsapp())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public ClientResponseDTO toDetailResponseDTO(Client entity) {
        List<AddressResponseDTO> addressDTOs = entity.getAddresses() != null
                ? entity.getAddresses().stream().map(addressMapper::toResponseDTO).toList()
                : Collections.emptyList();

        return ClientResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .taxId(entity.getTaxId())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .hasWhatsapp(entity.getHasWhatsapp())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .addresses(addressDTOs)
                .build();
    }

    public ClientResponseDTO toCompleteResponseDTO(Client entity) {
        return toDetailResponseDTO(entity);
    }

    public String normalizeTaxId(String taxId) {
        return taxId == null ? null : taxId.replaceAll("\\D", "");
    }
}
