package com.easybits.clientapi.controller;

import com.easybits.clientapi.dto.AddressErrorResponseDTO;
import com.easybits.clientapi.dto.AddressRequestDTO;
import com.easybits.clientapi.dto.AddressResponseDTO;
import com.easybits.clientapi.service.AddressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Tag(name = "Addresses", description = "Endpoints for client address management")
public class AddressController {

    private final AddressService addressService;

    @PostMapping("/api/v1/addresses")
    @Operation(summary = "Register a new address", description = "Creates a new address associated with a client identified by clientId in the request body.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Address created successfully",
                    content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input fields or missing client ID",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<AddressResponseDTO> create(@Valid @RequestBody AddressRequestDTO request) {
        AddressResponseDTO created = addressService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/api/v1/clients/{clientId}/addresses")
    @Operation(summary = "Register a new address for a client", description = "Creates a new address directly associated with the client identified by the path parameter.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Address created successfully",
                    content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input fields",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<AddressResponseDTO> createForClient(
            @Parameter(description = "Unique client UUID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID clientId,
            @Valid @RequestBody AddressRequestDTO request) {
        AddressResponseDTO created = addressService.createForClient(clientId, request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/api/v1/addresses/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/api/v1/addresses")
    @Operation(summary = "List all addresses", description = "Returns a list of addresses, optionally filtered by clientId.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Addresses retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found when filtering by clientId",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<List<AddressResponseDTO>> findAll(
            @Parameter(description = "Optional client UUID to filter addresses")
            @RequestParam(required = false) UUID clientId) {
        return ResponseEntity.ok(addressService.findAll(clientId));
    }

    @GetMapping("/api/v1/clients/{clientId}/addresses")
    @Operation(summary = "List addresses for a client", description = "Returns all addresses associated with the specified client.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Addresses retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<List<AddressResponseDTO>> findByClientId(
            @Parameter(description = "Unique client UUID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID clientId) {
        return ResponseEntity.ok(addressService.findAll(clientId));
    }

    @GetMapping("/api/v1/addresses/{id}")
    @Operation(summary = "Find address by UUID", description = "Retrieves details of a single address by its unique UUID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Address found",
                    content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Malformed UUID",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Address not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<AddressResponseDTO> findById(
            @Parameter(description = "Unique address UUID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id) {
        return ResponseEntity.ok(addressService.findById(id));
    }

    @PutMapping("/api/v1/addresses/{id}")
    @Operation(summary = "Update an existing address", description = "Updates fields of an existing address identified by its UUID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Address updated successfully",
                    content = @Content(schema = @Schema(implementation = AddressResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input fields",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Address not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<AddressResponseDTO> update(
            @Parameter(description = "Unique address UUID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id,
            @Valid @RequestBody AddressRequestDTO request) {
        return ResponseEntity.ok(addressService.update(id, request));
    }

    @DeleteMapping("/api/v1/addresses/{id}")
    @Operation(summary = "Delete an address", description = "Removes an address permanently by its UUID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Address deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Address not found",
                    content = @Content(schema = @Schema(implementation = AddressErrorResponseDTO.class)))
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Unique address UUID", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
            @PathVariable UUID id) {
        addressService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
