package com.easybits.clientapi.repository;

import com.easybits.clientapi.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AddressRepository extends JpaRepository<Address, UUID> {

    List<Address> findByClientId(UUID clientId);

    Optional<Address> findByIdAndClientId(UUID id, UUID clientId);

    void deleteByClientId(UUID clientId);
}
