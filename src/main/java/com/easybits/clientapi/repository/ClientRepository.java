package com.easybits.clientapi.repository;

import com.easybits.clientapi.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientRepository extends JpaRepository<Client, UUID> {

    Optional<Client> findByEmailIgnoreCase(String email);

    @Query("SELECT DISTINCT c FROM Client c LEFT JOIN FETCH c.addresses WHERE c.id = :id")
    Optional<Client> findByIdWithAddresses(@Param("id") UUID id);

    @Query("SELECT DISTINCT c FROM Client c LEFT JOIN FETCH c.addresses WHERE LOWER(c.email) = LOWER(:email)")
    Optional<Client> findByEmailWithAddresses(@Param("email") String email);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, UUID id);

    boolean existsByTaxId(String taxId);

    boolean existsByTaxIdAndIdNot(String taxId, UUID id);
}
