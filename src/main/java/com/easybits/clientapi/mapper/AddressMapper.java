package com.easybits.clientapi.mapper;

import com.easybits.clientapi.dto.AddressRequestDTO;
import com.easybits.clientapi.dto.AddressResponseDTO;
import com.easybits.clientapi.entity.Address;
import com.easybits.clientapi.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public Address toEntity(AddressRequestDTO dto, Client client) {
        return Address.builder()
                .address(dto.getAddress().trim())
                .cep(normalizeCep(dto.getCep()))
                .city(dto.getCity().trim())
                .state(dto.getState().trim())
                .client(client)
                .build();
    }

    public void updateEntity(Address entity, AddressRequestDTO dto) {
        entity.setAddress(dto.getAddress().trim());
        entity.setCep(normalizeCep(dto.getCep()));
        entity.setCity(dto.getCity().trim());
        entity.setState(dto.getState().trim());
    }

    public AddressResponseDTO toResponseDTO(Address entity) {
        return AddressResponseDTO.builder()
                .id(entity.getId())
                .clientId(entity.getClient() != null ? entity.getClient().getId() : null)
                .address(entity.getAddress())
                .cep(entity.getCep())
                .city(entity.getCity())
                .state(entity.getState())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public String normalizeCep(String cep) {
        return cep == null ? null : cep.replaceAll("\\D", "");
    }
}
