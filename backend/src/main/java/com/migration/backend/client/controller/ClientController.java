package com.migration.backend.client.controller;

import com.migration.backend.client.domain.Client;
import com.migration.backend.client.service.ClientService;
import com.migration.backend.common.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ApiResponse<List<Client>> getAllClients() {
        return ApiResponse.success(clientService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Client> getClientById(@PathVariable Long id) {
        Client client = clientService.findById(id);
        if (client == null) {
            return ApiResponse.error(HttpStatus.NOT_FOUND.value(), "Client not found");
        }
        return ApiResponse.success(client);
    }

    @PostMapping
    public ApiResponse<Client> createClient(@RequestBody Client client) {
        Client created = clientService.create(client);
        return ApiResponse.success("Client created successfully", created);
    }

    @PutMapping("/{id}")
    public ApiResponse<Client> updateClient(@PathVariable Long id, @RequestBody Client client) {
        Client updated = clientService.update(id, client);
        return ApiResponse.success("Client updated successfully", updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteClient(@PathVariable Long id) {
        clientService.delete(id);
        return ApiResponse.success("Client deleted successfully", null);
    }
}
