package com.easybits.clientapi.service;

import com.easybits.clientapi.dto.AddressRequestDTO;
import com.easybits.clientapi.dto.AddressResponseDTO;
import com.easybits.clientapi.entity.Address;
import com.easybits.clientapi.entity.Client;
import com.easybits.clientapi.exception.BusinessException;
import com.easybits.clientapi.exception.ResourceNotFoundException;
import com.easybits.clientapi.mapper.AddressMapper;
import com.easybits.clientapi.repository.AddressRepository;
import com.easybits.clientapi.repository.ClientRepository;
import com.easybits.clientapi.util.LogMaskingUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final ClientRepository clientRepository;
    private final AddressMapper addressMapper;

    @Transactional
    public AddressResponseDTO create(AddressRequestDTO request) {
        if (request.getClientId() == null) {
            throw new BusinessException("Client ID is required to create an address");
        }
        return createForClient(request.getClientId(), request);
    }

    @Transactional
    public AddressResponseDTO createForClient(UUID clientId, AddressRequestDTO request) {
        log.info("Starting address creation for clientId={}: cep={}, city={}, state={}",
                clientId,
                LogMaskingUtil.maskCep(request.getCep()),
                request.getCity(),
                request.getState());

        Client client = getClientOrThrow(clientId);
        request.setClientId(clientId);

        Address entity = addressMapper.toEntity(request, client);
        Address savedAddress = addressRepository.save(entity);

        log.info("Address created successfully: id={}, clientId={}",
                savedAddress.getId(), client.getId());

        return addressMapper.toResponseDTO(savedAddress);
    }

    @Transactional(readOnly = true)
    public List<AddressResponseDTO> findAll(UUID clientId) {
        if (clientId != null) {
            log.debug("Fetching addresses for clientId={}", clientId);
            getClientOrThrow(clientId);
            List<AddressResponseDTO> addresses = addressRepository.findByClientId(clientId)
                    .stream()
                    .map(addressMapper::toResponseDTO)
                    .toList();
            log.info("Address listing for client completed: clientId={}, total={}", clientId, addresses.size());
            return addresses;
        }

        log.debug("Fetching all registered addresses");
        List<AddressResponseDTO> addresses = addressRepository.findAll()
                .stream()
                .map(addressMapper::toResponseDTO)
                .toList();
        log.info("Address listing completed: total={}", addresses.size());
        return addresses;
    }

    @Transactional(readOnly = true)
    public AddressResponseDTO findById(UUID id) {
        log.debug("Fetching address by id={}", id);
        Address address = getAddressOrThrow(id);
        return addressMapper.toResponseDTO(address);
    }

    @Transactional
    public AddressResponseDTO update(UUID id, AddressRequestDTO request) {
        log.info("Starting address update: id={}", id);
        Address existingAddress = getAddressOrThrow(id);

        if (request.getClientId() != null && !request.getClientId().equals(existingAddress.getClient().getId())) {
            Client newClient = getClientOrThrow(request.getClientId());
            existingAddress.setClient(newClient);
        }

        addressMapper.updateEntity(existingAddress, request);
        Address updatedAddress = addressRepository.save(existingAddress);

        log.info("Address updated successfully: id={}, clientId={}",
                updatedAddress.getId(), updatedAddress.getClient().getId());

        return addressMapper.toResponseDTO(updatedAddress);
    }

    @Transactional
    public void delete(UUID id) {
        log.info("Starting address deletion: id={}", id);
        Address address = getAddressOrThrow(id);
        addressRepository.delete(address);
        log.info("Address deleted successfully: id={}", id);
    }

    private Address getAddressOrThrow(UUID id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with ID: " + id));
    }

    private Client getClientOrThrow(UUID clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + clientId));
    }
}
