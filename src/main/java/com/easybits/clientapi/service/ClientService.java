package com.easybits.clientapi.service;

import com.easybits.clientapi.dto.ClientRequestDTO;
import com.easybits.clientapi.dto.ClientResponseDTO;
import com.easybits.clientapi.entity.Client;
import com.easybits.clientapi.exception.BusinessException;
import com.easybits.clientapi.exception.ResourceNotFoundException;
import com.easybits.clientapi.mapper.ClientMapper;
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
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Transactional
    public ClientResponseDTO create(ClientRequestDTO request) {
        String normalizedEmail = request.getEmail().trim().toLowerCase();
        String normalizedTaxId = clientMapper.normalizeTaxId(request.getTaxId());

        log.info("Starting client creation: email={}, taxId={}, hasWhatsapp={}",
                LogMaskingUtil.maskEmail(normalizedEmail),
                LogMaskingUtil.maskTaxId(normalizedTaxId),
                request.getHasWhatsapp());

        if (clientRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new BusinessException("A client with the provided email already exists");
        }
        if (clientRepository.existsByTaxId(normalizedTaxId)) {
            throw new BusinessException("A client with the provided tax ID already exists");
        }

        Client entity = clientMapper.toEntity(request);
        Client savedClient = clientRepository.save(entity);

        log.info("Client created successfully: id={}, phone={}",
                savedClient.getId(), LogMaskingUtil.maskPhone(savedClient.getPhone()));

        return clientMapper.toResponseDTO(savedClient);
    }

    @Transactional(readOnly = true)
    public List<ClientResponseDTO> findAll() {
        log.debug("Fetching all registered clients");
        List<ClientResponseDTO> clients = clientRepository.findAll()
                .stream()
                .map(clientMapper::toResponseDTO)
                .toList();
        log.info("Client listing completed: total={}", clients.size());
        return clients;
    }

    @Transactional(readOnly = true)
    public ClientResponseDTO findById(UUID id) {
        log.debug("Fetching client by id={}", id);
        Client client = getClientOrThrow(id);
        return clientMapper.toResponseDTO(client);
    }

    @Transactional(readOnly = true)
    public ClientResponseDTO findByEmail(String email) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase();
        log.debug("Fetching client by email={}", LogMaskingUtil.maskEmail(normalizedEmail));
        Client client = clientRepository.findByEmailIgnoreCase(normalizedEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with email: " + email));
        return clientMapper.toResponseDTO(client);
    }

    @Transactional(readOnly = true)
    public ClientResponseDTO findByIdDetails(UUID id) {
        log.debug("Fetching client details with addresses by id={}", id);
        Client client = clientRepository.findByIdWithAddresses(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + id));
        return clientMapper.toDetailResponseDTO(client);
    }

    @Transactional(readOnly = true)
    public ClientResponseDTO findByEmailDetails(String email) {
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase();
        log.debug("Fetching client details with addresses by email={}", LogMaskingUtil.maskEmail(normalizedEmail));
        Client client = clientRepository.findByEmailWithAddresses(normalizedEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with email: " + email));
        return clientMapper.toDetailResponseDTO(client);
    }

    @Transactional
    public ClientResponseDTO update(UUID id, ClientRequestDTO request) {
        log.info("Starting client update: id={}", id);
        Client existingClient = getClientOrThrow(id);

        String normalizedEmail = request.getEmail().trim().toLowerCase();
        String normalizedTaxId = clientMapper.normalizeTaxId(request.getTaxId());

        if (clientRepository.existsByEmailIgnoreCaseAndIdNot(normalizedEmail, id)) {
            throw new BusinessException("Another client is already registered with the provided email");
        }
        if (clientRepository.existsByTaxIdAndIdNot(normalizedTaxId, id)) {
            throw new BusinessException("Another client is already registered with the provided tax ID");
        }

        clientMapper.updateEntity(existingClient, request);
        Client updatedClient = clientRepository.save(existingClient);

        log.info("Client updated successfully: id={}, email={}, taxId={}",
                updatedClient.getId(),
                LogMaskingUtil.maskEmail(updatedClient.getEmail()),
                LogMaskingUtil.maskTaxId(updatedClient.getTaxId()));

        return clientMapper.toResponseDTO(updatedClient);
    }

    @Transactional
    public void delete(UUID id) {
        log.info("Starting client deletion: id={}", id);
        Client client = getClientOrThrow(id);
        clientRepository.delete(client);
        log.info("Client deleted successfully: id={}", id);
    }

    private Client getClientOrThrow(UUID id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with ID: " + id));
    }
}
